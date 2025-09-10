import java.util.*;


        // 1: Any refund should be issued in full for a payment before considering next payment.
        // 2: Refund will be prioritized among different payment methods based on such order: CREDIT, CREDIT_CARD, PAYPAL.
        // 3: Refund should be issued to more recent payment.
        // List<String> transactions1 = Arrays.asList(
        //     "Payment1: Credit, 2023-01-10, $40",
        //     "Payment2: Paypal, 2023-01-15, $60"
        // );

        // List<String> transactions2 = Arrays.asList(
        //     "Payment1: Credit, 2023-01-15, $40",
        //     "Payment2: Paypal, 2023-01-10, $60",
        //     "Payment3: Paypal, 2023-01-20, $40",
        //     "Refund1: linked to Payment1, $20"
        // );

class ProcessRefund {

    PriorityQueue<Transaction> paymentQueue;
    Queue<Transaction> refundQueue;
    Map<String, Integer> paymentPrioMap;

    public ProcessRefund() {
        // Initialize payment priority map
        paymentPrioMap = new HashMap<>();
        paymentPrioMap.put("Credit", 1);
        paymentPrioMap.put("Credit_Card", 2);
        paymentPrioMap.put("Paypal", 3);
        paymentQueue = new PriorityQueue<>(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                // Compare by date (most recent first)
                if (paymentPrioMap.get(t1.paymentMethod).equals(paymentPrioMap.get(t2.paymentMethod))) {
                    // If dates are the same, compare by payment method priority
                    return t1.date.compareTo(t2.date);
                }
                return Integer.compare(paymentPrioMap.get(t1.paymentMethod), paymentPrioMap.get(t2.paymentMethod));
            }
        });
        refundQueue = new LinkedList<>();
    }

    public List<String> refund(List<String> transactions, int refundAmount) {
        int currentAmount = refundAmount;
        char c = 'a';
        List<String> refundListResult = new LinkedList<>();
        processedTransactions(transactions);
        while(!paymentQueue.isEmpty() && currentAmount != 0) {
            Transaction t = paymentQueue.poll();
            if (currentAmount > t.amount) {
                refundListResult.add("Refund " + c++ + ": linked to " + t.id + ", " + t.paymentMethod+ ", " + "$" + t.amount);
                currentAmount -= t.amount;
            } else {
                refundListResult.add("Refund " + c++ + ": linked to " + t.id + ", " + t.paymentMethod+ ", " + "$" + currentAmount);
                currentAmount = 0;
            }
        }
        // Implement refund logic based on the rules provided
        // This is a placeholder for the actual implementation
        return refundListResult;
    }

    private void processedTransactions(List<String> transactions) {
         paymentQueue = new PriorityQueue<>(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                // Compare by date (most recent first)
                if (paymentPrioMap.get(t1.paymentMethod).equals(paymentPrioMap.get(t2.paymentMethod))) {
                    // If dates are the same, compare by payment method priority
                    return t1.date.compareTo(t2.date);
                }
                return Integer.compare(paymentPrioMap.get(t1.paymentMethod), paymentPrioMap.get(t2.paymentMethod));
            }
        });
        refundQueue = new LinkedList<>();
        // Process the transactions to determine the order and amounts
        // This is a placeholder for the actual implementation
        for(String transaction: transactions) {
            String[] parts = transaction.split(":");
            String id = parts[0].trim();
            String details = parts[1].trim();
            if (id.startsWith("Payment")) {
                String[] paymentDetails = details.split(",");
                String paymentMethod = paymentDetails[0].trim();
                String date = paymentDetails[1].trim();
                int amount = Integer.parseInt(paymentDetails[2].replace("$", "").trim());
                Transaction payment = new Transaction("Payment", amount, date, paymentMethod, id);
                paymentQueue.add(payment);
                // Store or process the payment
            } else if (id.startsWith("Refund")) {
                String[] refundDetails = details.split(",");
                String linkedPayment = refundDetails[0].trim();
                int refundAmount = Integer.parseInt(refundDetails[1].replace("$", "").trim());
                Transaction refund = new Transaction("Refund", refundAmount, linkedPayment, id);
                refundQueue.add(refund);
                // Process the refund
            }
        }
        // process already processed transactions
        LinkedList<Transaction> transactionsList = new LinkedList<>();
        while (!paymentQueue.isEmpty()) {
            transactionsList.add(paymentQueue.poll());
        }
        while (!refundQueue.isEmpty()) {
            Transaction refund = refundQueue.poll();
            String targetPaymentId = refund.refundTarget;
            for (Transaction pmt : transactionsList) {
                if (pmt.id.equals(targetPaymentId)) {
                    pmt.amount -= refund.amount;
                    break;
                }
            }
        }
        for(Transaction transaction : transactionsList) {
            paymentQueue.add(transaction);
        }
        
    }

    class Transaction {
        String type;
        int amount;
        Date date;
        String paymentMethod;
        String id;
        String refundTarget;
        
        public Transaction(String type, int amount, String date, String paymentMethod, String id) {
            this.type = type;
            this.amount = amount;
            try {
            this.date = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(date);
            } catch (java.text.ParseException e) {
            throw new IllegalArgumentException("Invalid date format: " + date);
            }
            this.paymentMethod = paymentMethod;
            this.id = id;
        }

        public Transaction(String type, int amount, String refundTarget, String id) {
            this.type = type;
            this.amount = amount;
            this.refundTarget = refundTarget;
            this.id = id;
        }
    }
}