package api;

public final class ClienteApi {
    private final String baseUrl;
    private final char[] apiKey;

    public ClienteApi(String baseUrl, String apiKey) {
        if (baseUrl == null || baseUrl.isBlank()) throw new IllegalArgumentException("URL inválida.");
        if (apiKey == null || apiKey.isBlank()) throw new IllegalArgumentException("apiKey inválida.");
        this.baseUrl = baseUrl.trim();
        this.apiKey = apiKey.toCharArray();
    }

    @Override public String toString(){ return "ClienteApi{baseUrl='"+baseUrl+"', apiKey='***'}"; }

    public String get(String path) throws ErrorApi {
        String full = baseUrl + (path==null?"":path);
        String lower = full.toLowerCase();
        if (lower.contains("timeout")) throw new ErrorApi("Timeout de conexión.");
        if (lower.contains("404")) throw new ErrorApi("Recurso no encontrado (404).");
        if (lower.contains("bad")) throw new ErrorApi("Datos malformados.");
        if (apiKey.length==0) throw new ErrorApi("apiKey inválida.");
        return "{ \"status\":200, \"message\":\"OK\", \"url\":\""+ full +"\" }";
    }

    public void cerrar(){ for (int i=0;i<apiKey.length;i++) apiKey[i]='\0'; }
}
