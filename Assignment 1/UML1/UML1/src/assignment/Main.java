package assignment;

//CloudProviderDemo.java
//Ready to paste, compile and run.
//Demonstrates Figure 1: small focused interfaces and classes (Amazon, Dropbox).

import java.util.*;

/**
* Entry point and demo for Figure 1 (Interface Segregation).
*
* Clean-code features demonstrated:
*  - Small, focused interfaces (Interface Segregation Principle)
*  - Meaningful names
*  - Extracted helper methods for logging and validation
*  - Single Responsibility: each class handles one concept
*/
public class Main {

 public static void main(String[] args) {
     // Create providers
     AmazonCloud amazon = new AmazonCloud();
     DropboxCloud dropbox = new DropboxCloud();

     // Use hosting API
     amazon.createServer("us-east-1");              // create 1
     amazon.createServer("eu-west-1");              // create 2

     // Use storage API
     byte[] data = "Hello, world!".getBytes();
     amazon.storeFile("greeting.txt", data);
     dropbox.storeFile("photo.jpg", new byte[] {0x10, 0x20, 0x30});

     // Use CDN API (only available on providers implementing CDNProvider)
     System.out.println("Amazon CDN address => " + amazon.getCDNAddress());

     // List servers (show simple listing)
     System.out.println("Amazon servers: " + Arrays.toString(amazon.listServers("any")));

     // Retrieve a file
     Optional<byte[]> maybe = amazon.getFile("greeting.txt");
     maybe.ifPresent(bytes -> System.out.println("Fetched greeting.txt length = " + bytes.length));

     // Attempt a Dropbox fetch of a non-existing file (shows graceful API)
     dropbox.getFile("missing.png").ifPresentOrElse(
         b -> System.out.println("Found file in Dropbox"),
         () -> System.out.println("File missing in Dropbox")
     );
 }
}

/* ============================
Interfaces (small & focused)
============================ */

/**
* Hosting-specific operations (servers).
* Single responsibility: only server related methods here.
*/
interface CloudHostingProvider {
 void createServer(String region);
 String[] listServers(String region);
}

/**
* CDN-specific operations (address retrieval).
* Split because not all providers offer CDN.
*/
interface CDNProvider {
 String getCDNAddress();
}

/**
* Storage-specific operations.
* Small interface for storing/retrieving files.
*/
interface CloudStorageProvider {
 void storeFile(String name, byte[] content);
 Optional<byte[]> getFile(String name);
}

/* ============================
Implementations (Amazon, Dropbox)
============================ */

/**
* AmazonCloud implements hosting, CDN and storage responsibilities.
* Demonstrates interface composition: one concrete provider implements multiple small interfaces.
*/
class AmazonCloud implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

 private final Map<String, byte[]> storage = new HashMap<>();
 private final List<String> servers = new ArrayList<>();
 private final String providerTag = "[Amazon]";

 @Override
 public void createServer(String region) {
     String serverName = createServerName(region);
     servers.add(serverName);
     log("Created server: " + serverName);
 }

 @Override
 public String[] listServers(String region) {
     // Note: in a real system we'd filter by region. Here we return all to keep demo simple.
     return servers.toArray(new String[0]);
 }

 @Override
 public void storeFile(String name, byte[] content) {
     if (isInvalidName(name)) {
         log("storeFile: invalid name");
         return;
     }
     storage.put(name, Arrays.copyOf(content, content.length)); // defensive copy
     log("Stored file: " + name + " (" + content.length + " bytes)");
 }

 @Override
 public Optional<byte[]> getFile(String name) {
     if (isInvalidName(name)) {
         log("getFile: invalid name");
         return Optional.empty();
     }
     byte[] found = storage.get(name);
     if (found == null) {
         log("File not found: " + name);
         return Optional.empty();
     }
     // return copy to avoid exposing internal map reference
     return Optional.of(Arrays.copyOf(found, found.length));
 }

 @Override
 public String getCDNAddress() {
     // simple deterministic CDN address for demo:
     return "https://cdn.amazon.example/" + (storage.isEmpty() ? "" : "assets/");
 }

 /* ==============
    Helper methods
    ============== */

 // Extracted method to build server names (single responsibility & extraction)
 private String createServerName(String region) {
     return "amazon-" + sanitize(region) + "-" + (servers.size() + 1);
 }

 // Extracted logging method to centralize logging format
 private void log(String message) {
     System.out.println(providerTag + " " + message);
 }

 // Small validation extracted into a method
 private boolean isInvalidName(String name) {
     return name == null || name.trim().isEmpty();
 }

 // Basic sanitization helper (keeps method small and readable)
 private String sanitize(String text) {
     if (text == null) return "unknown";
     return text.trim().replaceAll("\\s+", "-").toLowerCase();
 }
}

/**
* DropboxCloud implements only storage responsibilities.
* Good example of Interface Segregation: Dropbox is not forced to implement hosting/CDN APIs.
*/
class DropboxCloud implements CloudStorageProvider {

 private final Map<String, byte[]> storage = new HashMap<>();
 private final String providerTag = "[Dropbox]";

 @Override
 public void storeFile(String name, byte[] content) {
     if (isInvalidName(name)) {
         log("storeFile invalid name");
         return;
     }
     storage.put(name, Arrays.copyOf(content, content.length));
     log("Stored file: " + name);
 }

 @Override
 public Optional<byte[]> getFile(String name) {
     if (isInvalidName(name)) {
         log("getFile invalid name");
         return Optional.empty();
     }
     byte[] found = storage.get(name);
     if (found == null) {
         log("File not found: " + name);
         return Optional.empty();
     }
     return Optional.of(Arrays.copyOf(found, found.length));
 }

 private void log(String message) {
     System.out.println(providerTag + " " + message);
 }

 private boolean isInvalidName(String name) {
     return name == null || name.trim().isEmpty();
 }
}
