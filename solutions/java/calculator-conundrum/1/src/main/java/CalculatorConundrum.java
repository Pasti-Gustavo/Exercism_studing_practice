class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) {
        StringBuilder outputCalculate = new StringBuilder();
        if (operation == null){
            throw new IllegalArgumentException("Operation cannot be null");
        }
        if (operation == ""){
            throw new IllegalArgumentException("Operation cannot be empty");
        }
        int result;
        switch (operation) {
            case "+":
                result = operand1 + operand2;
                break;
            case "*":
                result = operand1 *operand2;
                break;
            case "/":
                try{
                    result = operand1 / operand2;
                }catch(ArithmeticException byZero){
                    throw new IllegalOperationException("Division by zero is not allowed",byZero);
                }
                break;      
            default:
                throw new IllegalOperationException("Operation '"+operation+"' does not exist");
        };
        outputCalculate.append(operand1);
        outputCalculate.append(" ");
        outputCalculate.append(operation);
        outputCalculate.append(" ");
        outputCalculate.append(operand2);
        outputCalculate.append(" = ");
        outputCalculate.append(result);
        return outputCalculate.toString();
    }
}

