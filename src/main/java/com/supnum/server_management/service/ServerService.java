package com.supnum.server_management.service;

import com.supnum.server_management.model.Server;
import java.util.List;

public interface ServerService {
    
    Server createServer(Server server);
    
    List<Server> listServers();
    
    Server renameServer(Long serverId, String newName);
    
    Boolean getServerStatus(Long serverId);  // Utiliser Boolean (objet) au lieu de boolean pour permettre null
    
    Server startServer(Long serverId);
    
    Server stopServer(Long serverId);
    
    void deleteServer(Long serverId);  // Retour void
}