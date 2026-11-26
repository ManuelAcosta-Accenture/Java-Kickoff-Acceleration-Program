void main(){
    String sentence;

    //Java is great and Java is powerful
    sentence = IO.readln("Escribe una palabra: ");
    String[] words = sentence.split(" ");

    Map<String,Integer> counts = new LinkedHashMap<>();
    int count;

    for (String word : words){
        counts.put(word, counts.getOrDefault(word, 0)+1);
    }

    for (Map.Entry<String, Integer> countResult : counts.entrySet()){

        IO.println(countResult.getKey() +" = "+countResult.getValue());
    }

}
