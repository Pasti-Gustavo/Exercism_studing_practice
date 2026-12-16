class SqueakyClean {
    static String clean(String identifier) {
        StringBuilder stringToClean = new StringBuilder();
        char[] arrayIdentifier = identifier.toCharArray();

        /*tarefa 1 limpando os espaços vazios e troca por '_'*/
        for (char daVez: arrayIdentifier){
            if(Character.isWhitespace(daVez)){
                stringToClean.append('_');
            }
            else{
                stringToClean.append(daVez);
            }
        }
        /*tarefa 2 kebab-case to camel case */
       for (int i= 0; i<= stringToClean.length() -1; i++){
            if(stringToClean.charAt(i) == '-'){
                stringToClean.setCharAt(i+1,Character.toUpperCase(stringToClean.charAt(i + 1)));
                stringToClean.deleteCharAt(i);
            }
       }
        /*tarefa 3  trocar letras por numeros */
       for (int l= 0; l<= stringToClean.length() -1; l++){
            switch (stringToClean.charAt(l)) {
                case '4':
                    stringToClean.replace(l,l+1,"a");
                    break;
                case '3':
                    stringToClean.replace(l,l+1,"e");
                    break;
                case '0':
                    stringToClean.replace(l,l+1,"o");
                    break;
                case '1':
                    stringToClean.replace(l,l+1,"l");
                    break;
                case '7':
                    stringToClean.replace(l,l+1,"t");
                    break;
                default:
                    break;
            }
       }
        /*tarefa 4 remover caractere especiais */
       for(int k = 0; k < stringToClean.length(); k++){
           if (!Character.isLetterOrDigit(stringToClean.charAt(k))){
                if (stringToClean.charAt(k) == '_'){
                    
                }else{
                    stringToClean.deleteCharAt(k);
                    k--;
                }
           }
       }
        return stringToClean.toString();
        
    }
}