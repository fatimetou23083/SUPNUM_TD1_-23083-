package com.supnum.server_management.controller;

import com.supnum.server_management.dto.RenameServerRequest;
import com.supnum.server_management.dto.ServerRequest;
import com.supnum.server_management.model.Server;
import com.supnum.server_management.service.ServerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Validated
@Tag(name = "Serveurs", description = "API REST de gestion et de monitoring des serveurs")
public class ServerController {

    private final ServerService serverService;

    @Autowired
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @Operation(summary = "Créer un serveur")
    @PostMapping
    public ResponseEntity<Server> createServer(@Valid @RequestBody ServerRequest request) {
        Server server = new Server(request.getName().trim(), request.getIpAddress().trim());
        Server createdServer = serverService.createServer(server);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdServer);
    }

    @Operation(summary = "Lister tous les serveurs")
    @GetMapping
    public ResponseEntity<List<Server>> listServers() {
        return ResponseEntity.ok(serverService.listServers());
    }

    @Operation(summary = "Renommer un serveur")
    @PutMapping("/{id}/name")
    public ResponseEntity<Server> renameServer(@PathVariable Long id,
                                               @Valid @RequestBody RenameServerRequest request) {
        Server updatedServer = serverService.renameServer(id, request.getNewName().trim());
        return ResponseEntity.ok(updatedServer);
    }

    @Operation(summary = "Obtenir le statut d'un serveur")
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.getServerStatus(id));
    }

    @Operation(summary = "Démarrer un serveur")
    @PutMapping("/{id}/start")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    @Operation(summary = "Arrêter un serveur")
    @PutMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    @Operation(summary = "Supprimer un serveur arrêté")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}