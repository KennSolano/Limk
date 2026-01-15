package PUNTODEVENTA;

public class Imagen {
    private int id;
    private String filename;
    private String mimeType;
    private long size;
    private byte[] data;

    public Imagen(int id, String filename, String mimeType, long size, byte[] data) {
        this.id = id;
        this.filename = filename;
        this.mimeType = mimeType;
        this.size = size;
        this.data = data;
    }

    public int getId() { return id; }
    public String getFilename() { return filename; }
    public String getMimeType() { return mimeType; }
    public long getSize() { return size; }
    public byte[] getData() { return data; }
}
