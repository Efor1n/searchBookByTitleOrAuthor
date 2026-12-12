static Path path = Path.of("data","books.bin");
void main() throws IOException{
    var a = "Агата Кристи";
    search(a);
}

void search(String information) throws IOException{
    List<Book> books = new ArrayList<>();
    loadBooks(books, path);
    List<String> result = new ArrayList<>();
    for (var elem: books){
        if (information.equals(elem.author()) || information.equals(elem.title())){
            result.add(elem.author() +
            ", " + elem.title() +
            ", " + elem.year() +
            ", " + elem.pages() +
            ", " + (elem.binding()? "т": "м") +
            ", " + elem.genre() + ", " +
            elem.price()
            );
        }
    }
    for(var elem: result){
        System.out.println(elem);
    }
}

void loadBooks(List<Book> books, Path filePath) throws IOException {
    books.clear();
    try (DataInputStream in = new DataInputStream(
            new BufferedInputStream(Files.newInputStream(filePath)))) {

        int count = in.readInt();
        for (int i = 0; i < count; i++) {
            books.add(new Book(
                    in.readUTF(),   // title
                    in.readUTF(),   // author
                    in.readInt(),   // year
                    in.readInt(),   // pages
                    in.readBoolean(),   // binding
                    in.readUTF(),   // genre
                    in.readDouble()    // price
            ));
        }
    }
}
