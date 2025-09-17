//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Composition HW"));


    Folder demo1 = new Folder("demo 1");    //root
    Folder sourceFiles = new Folder("sourceFiles"); //first folder
    demo1.addFolder(sourceFiles);
    Folder phalcon = new Folder(".phalcon");        //add its children
    sourceFiles.addFolder(phalcon);
    Folder app = new Folder("app");     //2nd folder
    sourceFiles.addFolder(app);
    Folder config = new Folder("config");       //add app's children
    app.addFolder(config);
    Folder controllers = new Folder("controllers");
    app.addFolder(controllers);
    Folder library = new Folder("library");
    app.addFolder(library);
    Folder migrations = new Folder("migrations");
    app.addFolder(migrations);
    Folder models = new Folder("models");
    app.addFolder(models);
    Folder views = new Folder("views");
    app.addFolder(views);

    Folder cache = new Folder("cache"); //3rd
    sourceFiles.addFolder(cache);
    Folder publicFolder = new Folder("public"); //4th
    sourceFiles.addFolder(publicFolder);
    File htaccess = new File(".htaccess", publicFolder);    //add its files
    File htrouter = new File(".htrouter.php", publicFolder);
    File index = new File("index.html",publicFolder);

    Folder includePath = new Folder("Include Path"); //5th
    demo1.addFolder(includePath);
    Folder remoteFiles = new Folder("Remote Files"); //6th
    demo1.addFolder(remoteFiles);


    demo1.print(0);

    IO.println(String.format("Deleting app folder..."));
    sourceFiles.deleteFolder(app);
    demo1.print(0);



    IO.println(String.format("Deleting public folder..."));
    sourceFiles.deleteFolder(publicFolder);
    demo1.print(0);

    //in a C++ environment, I would write the deconstructor to delete the children folders and files recursively.
    //Java instead lets the garbage collector see that there is nothing pointing to the children and deletes them.
    //With the way I instantiated them for this program, there is still something pointing to them, so the files and folder object are still in memory.
    //If I have never named the variables while creating the tree, it would simply let the garbage collector delete them.
}
