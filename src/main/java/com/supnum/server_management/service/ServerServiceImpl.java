package com.supnum.server_management.service;

import com.supnum.server_management.exception.ResourceNotFoundException;
import com.supnum.server_management.model.Server;
import com.supnum.server_management.repository.ServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ServerServiceImpl implements ServerService {

    private final ServerRepository serverRepository;

    @Autowired
    public ServerServiceImpl(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }
    
    // 1. Créer un serveur
    @Override
    @Transactional
    public Server createServer(Server server) {
        validateServer(server);

        if (serverRepository.existsByIpAddress(server.getIpAddress())) {
            throw new IllegalArgumentException("Un serveur avec cette adresse IP existe déjà");
        }

        server.setStatus(false);
        return serverRepository.save(server);
    }
    
    // 2. Lister tous les serveurs
    @Override
    public List<Server> listServers() {
        return serverRepository.findAll();
    }
    
    // 3. Renommer un serveur
    @Override
    @Transactional
    public Server renameServer(Long serverId, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nouveau nom ne peut pas être vide");
        }
        
        Server server = findServer(serverId);
        server.setName(newName.trim());
        return serverRepository.save(server);
    }
    
    // 4. Récupérer le statut d'un serveur
    @Override
    public Boolean getServerStatus(Long serverId) {
        return findServer(serverId).getStatus();
    }
    
    // 5. Démarrer un serveur
    @Override
    @Transactional
    public Server startServer(Long serverId) {
        Server server = findServer(serverId);
        server.setStatus(true);
        return serverRepository.save(server);
    }
    
    // 6. Arrêter un serveur
    @Override
    @Transactional
    public Server stopServer(Long serverId) {
        Server server = findServer(serverId);
        server.setStatus(false);
        return serverRepository.save(server);
    }
    
    // 7. Supprimer un serveur
    @Override
    @Transactional
    public void deleteServer(Long serverId) {
        Server server = findServer(serverId);
        
        if (Boolean.TRUE.equals(server.getStatus())) {
            throw new IllegalStateException("Impossible de supprimer un serveur en cours d'exécution");
        }

        serverRepository.deleteById(serverId);
    }

    private Server findServer(Long serverId) {
        return serverRepository.findById(serverId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Serveur introuvable avec l'identifiant " + serverId));
    }

    private void validateServer(Server server) {
        if (server == null) {
            throw new IllegalArgumentException("Les informations du serveur sont requises");
        }
        if (server.getName() == null || server.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du serveur ne peut pas être vide");
        }
        if (server.getIpAddress() == null || server.getIpAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("L'adresse IP ne peut pas être vide");
        }
    }
}