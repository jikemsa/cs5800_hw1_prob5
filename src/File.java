public class File {
    private String fileName;

    public File(String fileName, Folder folder) {
        this.fileName = fileName;
        folder.addFile(this);
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void print(int i){
        String indent = "";
        for(int j = 0; j< i; j++){
            indent+="\t";
        }
        IO.println(String.format(indent+fileName));
    }
}
