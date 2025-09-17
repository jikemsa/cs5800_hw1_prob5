import java.util.ArrayList;

public class Folder {


    private ArrayList<Folder> folders;
    private ArrayList<File> files;
    private String folderName;

    public ArrayList<Folder> getFolders() {
        return folders;
    }

    public void setFolders(ArrayList<Folder> folders) {
        this.folders = folders;
    }

    public void addFolder(Folder folder){
        folders.add(folder);
    }
    public void deleteFolder(Folder folder){
        folders.remove(folder);
    }

    public ArrayList<File> getFiles() {
        return files;
    }

    public void setFiles(ArrayList<File> files) {
        this.files = files;
    }

    public void addFile(File file){
        files.add(file);
    }
    public void deleteFile(File file){
        files.remove(file);
    }

    public Folder(ArrayList<Folder> folders, ArrayList<File> files, String folderName) {
        this.folders = folders;
        this.files = files;
        this.folderName = folderName;
    }

    public Folder(String folderName){
        folders = new ArrayList<Folder>();
        files = new ArrayList<File>();
        this.folderName = folderName;
    }

    public void print(int i){
        String indent = "";
        for(int j = 0; j< i; j++){
            indent+="\t";
        }

        IO.println(String.format(indent+folderName));
        for(int k = 0; k <folders.size(); k++){
            folders.get(k).print(i+1);
        }
        for(int l = 0; l < files.size(); l++){
            files.get(l).print(i+1);
        }
    }

}
