package com.supnum.server_management.soap;

import com.supnum.server_management.model.Server;
import com.supnum.server_management.service.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.com/server-management";

    private final ServerService serverService;

    @Autowired
    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        Server server = new Server(request.getName().trim(), request.getIpAddress().trim());
        Server createdServer = serverService.createServer(server);
        
        CreateServerResponse response = new CreateServerResponse();
        response.setServer(mapToSoapServer(createdServer));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        List<Server> servers = serverService.listServers();
        
        ListServersResponse response = new ListServersResponse();
        servers.forEach(server -> response.getServers().add(mapToSoapServer(server)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {
        Boolean status = serverService.getServerStatus(request.getId());
        
        GetServerStatusResponse response = new GetServerStatusResponse();
        response.setStatus(status);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        Server server = serverService.startServer(request.getId());
        
        StartServerResponse response = new StartServerResponse();
        response.setServer(mapToSoapServer(server));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        Server server = serverService.stopServer(request.getId());
        
        StopServerResponse response = new StopServerResponse();
        response.setServer(mapToSoapServer(server));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        Server server = serverService.renameServer(request.getId(), request.getNewName().trim());
        
        RenameServerResponse response = new RenameServerResponse();
        response.setServer(mapToSoapServer(server));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        serverService.deleteServer(request.getId());
        
        DeleteServerResponse response = new DeleteServerResponse();
        response.setMessage("Serveur supprimé avec succès");
        return response;
    }

    private com.supnum.server_management.soap.Server mapToSoapServer(Server server) {
        com.supnum.server_management.soap.Server soapServer = new com.supnum.server_management.soap.Server();
        soapServer.setId(server.getId());
        soapServer.setName(server.getName());
        soapServer.setIpAddress(server.getIpAddress());
        soapServer.setStatus(server.getStatus());
        return soapServer;
    }
}

