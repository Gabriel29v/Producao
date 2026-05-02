void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<String> list = new ArrayList<>();

    list.add("Marcos");
    list.add("Ana");
    list.add("Pablo");
    list.add("Matheus");
    list.add("Davi");

    list.removeIf(x -> x.charAt(0) == 'A');

    for (String x : list) {
        System.out.println(x);
    }
}
