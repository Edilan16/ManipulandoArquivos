void main() {
    String[]lines = new String[]{"Good morning","Good Afternoon","Good Evening","Good Night"};
    String path = "C:\\temp\\out.txt"; // local para cria arquivo
    try(BufferedWriter bw = new BufferedWriter(new FileWriter(path,true))){//o parametro true permite que escreva no final e não sobrescreva
        for(String line : lines){
            bw.write(line);
            bw.newLine();
        }
    }
    catch (IOException e){
        e.printStackTrace();
    }
}