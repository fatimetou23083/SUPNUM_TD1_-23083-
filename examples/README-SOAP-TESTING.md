# Guide de test du service SOAP avec Postman

## Configuration dans Postman

1. **Méthode** : `POST`
2. **URL** : `http://localhost:8081/ws`
3. **Headers** :
   - `Content-Type: text/xml; charset=utf-8`
   - `SOAPAction: ""` (peut être vide)

## Opérations disponibles

### 1. Créer un serveur (createServer)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:createServerRequest>
         <ser:name>Serveur Web 1</ser:name>
         <ser:ipAddress>192.168.1.100</ser:ipAddress>
      </ser:createServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 2. Lister tous les serveurs (listServers)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:listServersRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```

### 3. Obtenir le statut d'un serveur (getServerStatus)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:getServerStatusRequest>
         <ser:id>1</ser:id>
      </ser:getServerStatusRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 4. Démarrer un serveur (startServer)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:startServerRequest>
         <ser:id>1</ser:id>
      </ser:startServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 5. Arrêter un serveur (stopServer)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:stopServerRequest>
         <ser:id>1</ser:id>
      </ser:stopServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 6. Renommer un serveur (renameServer)

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:renameServerRequest>
         <ser:id>1</ser:id>
         <ser:newName>Nouveau Nom Serveur</ser:newName>
      </ser:renameServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 7. Supprimer un serveur (deleteServer)

**Note** : Un serveur en cours d'exécution ne peut pas être supprimé. Arrêtez-le d'abord avec `stopServer`.

**Body (raw XML)** :
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://supnum.com/server-management">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:deleteServerRequest>
         <ser:id>1</ser:id>
      </ser:deleteServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

## Étapes dans Postman

1. Créer une nouvelle requête POST
2. URL : `http://localhost:8081/ws`
3. Onglet "Headers" :
   - `Content-Type: text/xml; charset=utf-8`
4. Onglet "Body" :
   - Sélectionner "raw"
   - Choisir "XML" dans le menu déroulant
   - Coller l'une des requêtes ci-dessus
5. Cliquer sur "Send"

## Réponse attendue

Une réponse SOAP avec le format :
```xml
<soap:Envelope>
   <soap:Body>
      <createServerResponse>
         <server>
            <id>1</id>
            <name>Serveur Web 1</name>
            <ipAddress>192.168.1.100</ipAddress>
            <status>false</status>
         </server>
      </createServerResponse>
   </soap:Body>
</soap:Envelope>
```

