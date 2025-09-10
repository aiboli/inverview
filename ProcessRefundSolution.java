import java.util.*;

class ProcessRefundSolution {
    public static void main(String[] args) {
        // 1: Any refund should be issued in full for a payment before considering next payment.
        // 2: Refund will be prioritized among different payment methods based on such order: CREDIT, CREDIT_CARD, PAYPAL.
        // 3: Refund should be issued to more recent payment.
        List<String> transactions1 = Arrays.asList(
            "Payment1: Credit, 2023-01-10, $40",
            "Payment2: Paypal, 2023-01-15, $60"
        );

        List<String> transactions2 = Arrays.asList(
            "Payment1: Credit, 2023-01-15, $40",
            "Payment2: Paypal, 2023-01-10, $60",
            "Payment3: Paypal, 2023-01-20, $40",
            "Refund1: linked to Payment1, $20"
        );

        ProcessRefund pr = new ProcessRefund();
        
        // Test Case 1: Basic refund with payment method priority (Credit > Paypal)
        System.out.println("=== Test Case 1: Payment Method Priority ===");
        List<String> result1 = pr.refund(transactions1, 50);
        for(String s : result1) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 2: Refund with existing refunds and date priority
        System.out.println("=== Test Case 2: Existing Refunds & Date Priority ===");
        List<String> result2 = pr.refund(transactions2, 80);
        for(String s : result2) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 3: All payment methods priority test (Credit > Credit_Card > Paypal)
        System.out.println("=== Test Case 3: All Payment Methods Priority ===");
        List<String> transactions3 = Arrays.asList(
            "Payment1: Paypal, 2023-01-20, $100",
            "Payment2: Credit_Card, 2023-01-15, $80",
            "Payment3: Credit, 2023-01-10, $60"
        );
        List<String> result3 = pr.refund(transactions3, 150);
        for(String s : result3) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 4: Same payment method, different dates (recent first)
        System.out.println("=== Test Case 4: Same Payment Method, Date Priority ===");
        List<String> transactions4 = Arrays.asList(
            "Payment1: Credit, 2023-01-05, $50",
            "Payment2: Credit, 2023-01-20, $70",
            "Payment3: Credit, 2023-01-15, $40"
        );
        List<String> result4 = pr.refund(transactions4, 100);
        for(String s : result4) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 5: Partial refund within single payment
        System.out.println("=== Test Case 5: Partial Refund ===");
        List<String> transactions5 = Arrays.asList(
            "Payment1: Credit, 2023-01-10, $100"
        );
        List<String> result5 = pr.refund(transactions5, 30);
        for(String s : result5) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 6: Exact amount refund
        System.out.println("=== Test Case 6: Exact Amount Refund ===");
        List<String> transactions6 = Arrays.asList(
            "Payment1: Paypal, 2023-01-10, $50",
            "Payment2: Credit, 2023-01-15, $25"
        );
        List<String> result6 = pr.refund(transactions6, 75);
        for(String s : result6) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 7: Refund amount exceeds total payments
        System.out.println("=== Test Case 7: Refund Exceeds Total ===");
        List<String> transactions7 = Arrays.asList(
            "Payment1: Credit, 2023-01-10, $30",
            "Payment2: Paypal, 2023-01-15, $20"
        );
        List<String> result7 = pr.refund(transactions7, 100);
        for(String s : result7) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 8: Complex scenario with multiple existing refunds
        System.out.println("=== Test Case 8: Multiple Existing Refunds ===");
        List<String> transactions8 = Arrays.asList(
            "Payment1: Credit, 2023-01-20, $100",
            "Payment2: Credit_Card, 2023-01-15, $80",
            "Payment3: Paypal, 2023-01-10, $60",
            "Refund1: linked to Payment1, $30",
            "Refund2: linked to Payment2, $20"
        );
        List<String> result8 = pr.refund(transactions8, 120);
        for(String s : result8) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 9: No payments available
        System.out.println("=== Test Case 9: No Payments ===");
        List<String> transactions9 = Arrays.asList();
        List<String> result9 = pr.refund(transactions9, 50);
        for(String s : result9) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 10: Only refunds in transaction list
        System.out.println("=== Test Case 10: Only Refunds ===");
        List<String> transactions10 = Arrays.asList(
            "Refund1: linked to Payment1, $30",
            "Refund2: linked to Payment2, $20"
        );
        List<String> result10 = pr.refund(transactions10, 50);
        for(String s : result10) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 11: Zero refund amount
        System.out.println("=== Test Case 11: Zero Refund Amount ===");
        List<String> transactions11 = Arrays.asList(
            "Payment1: Credit, 2023-01-10, $100"
        );
        List<String> result11 = pr.refund(transactions11, 0);
        for(String s : result11) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 12: Mixed dates and payment methods - comprehensive test
        System.out.println("=== Test Case 12: Comprehensive Mixed Scenario ===");
        List<String> transactions12 = Arrays.asList(
            "Payment1: Paypal, 2023-01-25, $150",      // Most recent Paypal
            "Payment2: Credit, 2023-01-20, $100",      // Recent Credit (highest priority)
            "Payment3: Credit_Card, 2023-01-22, $80",  // Most recent Credit_Card
            "Payment4: Credit, 2023-01-10, $60",       // Older Credit
            "Payment5: Paypal, 2023-01-15, $40",       // Older Paypal
            "Refund1: linked to Payment2, $25"         // Existing refund on recent Credit
        );
        List<String> result12 = pr.refund(transactions12, 200);
        for(String s : result12) {
            System.out.println(s);
        }
        System.out.println();

        // Test Case 13: Edge case - payment fully refunded already
        System.out.println("=== Test Case 13: Payment Fully Refunded ===");
        List<String> transactions13 = Arrays.asList(
            "Payment1: Credit, 2023-01-20, $50",
            "Payment2: Paypal, 2023-01-15, $30",
            "Refund1: linked to Payment1, $50"  // Payment1 fully refunded
        );
        List<String> result13 = pr.refund(transactions13, 40);
        for(String s : result13) {
            System.out.println(s);
        }
        System.out.println();

    }
}