package lab5;

interface QueryStatement {

    void executeQuery(String query);

}

class QueryExecutor implements QueryStatement {

    private final String connectionUrl;

    public QueryExecutor(String connectionUrl) {
        this.connectionUrl = connectionUrl;
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Executing query: " + query + " from url: " + connectionUrl);
    }

}

class TransactionProxy implements QueryStatement {

    private final QueryExecutor queryExecutor;

    public TransactionProxy(QueryExecutor queryExecutor) {
        this.queryExecutor = queryExecutor;
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Beginning transaction");
        this.queryExecutor.executeQuery(query);
        System.out.println("Committing transaction");
    }

}

class Main {

    public static void main(String[] args) {
        TransactionProxy transactionProxy = new TransactionProxy(new QueryExecutor("localhost"));
        transactionProxy.executeQuery("SELECT * FROM client");
    }

}
