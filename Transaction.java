class Transaction {
    String type; // income or expense
    String title;
    double amount;

    Transaction(String type, String title, double amount) {
        this.type = type;
        this.title = title;
        this.amount = amount;
    }
}
