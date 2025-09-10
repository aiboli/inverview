class GuessNumberSolution {
    public static void main(String[] args) {
        GuessNumber gn = new GuessNumber("4567");
        String result = gn.guessNumber("6666");
        System.out.println(result);
    }
}