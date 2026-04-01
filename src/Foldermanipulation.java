void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a folder path: ");
    String strPath = sc.nextLine();
    File path = new File(strPath);
    File[]folders = path.listFiles(File::isDirectory);
    System.out.println("Folders");
    for(File folder : folders){
        System.out.println(folder.getAbsolutePath());//caminho completo
        System.out.print("GetParent: "+folder.getParent());
        System.out.println("GetPath: "+folder.getPath());
        
    }
    File[]files = path.listFiles(File::isFile);
    System.out.println("Files");
    for (File file : files){
        System.out.println(file);
    }
    boolean sucess = new File(strPath + "\\subdir").mkdir();
    System.out.println("Folder created: "+ sucess);
    sc.close();
}