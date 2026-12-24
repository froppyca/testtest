//public class some {
//}
//int[] grades = {85, 42, 91, 67, 55, 78, 34, 90, 61, 73};
//char[] letterGrades = new char[grades.length];
//int min = grades[0];
//int max = grades[0];
//int sum = 0;
//int done = 0; //это для сдавших
//boolean allDone = true;
////найти максимальную и минимальную оценку;
//        for (int i = 0; i < grades.length; i++) {
//
//        if (max < grades[i]) {
//max = grades[i];
//        }
//        if (min > grades[i]){
//min = grades[i];
//        }
//        //сдавшие
//        if(grades[i] >= 60){
//done++;
//        }
//        if(grades[i] < 60){
//allDone=false;
//        }
////sum
//sum = (sum + grades[i]);
//        }
//sum =  sum / grades.length;
//        System.out.println("max: " + max);
//        System.out.println("min: " + min);
//        System.out.println("sum: " + sum);
//        System.out.println("сдали " + done + " из " + grades.length);
//        System.out.println("весь класс сдал: " + allDone);
//
//        for (int i = 0; i < grades.length; i++){
//        if(grades[i] <= 100 && grades[i] >= 90){
//letterGrades[i]='A';
//        }else if(grades[i] <= 89 && grades[i] >= 75){
//letterGrades[i]='B';
//        }else if(grades[i] <= 74 && grades[i] >= 60){
//letterGrades[i]='C';
//        }else if(grades[i] < 60){
//letterGrades[i]='F';
//        }
//        }
//        for (int i = 0; i < grades.length; i++){
//        System.out.println(grades[i] + " " + letterGrades[i]);
//        }
//
//
//задание на палиндром
//String[] words = {"level", "hello", "racecar", "world", "madam"};
//
//        for (int i = 0; i < words.length; i++) {
//        if (isPalindrome(words[i])) {
//        System.out.println(words[i] + " ето палиндром");
//            } else {
//                    System.out.println(words[i] + " ето не палинром");
//            }
//                    }
//                    }
//
//public static boolean isPalindrome(String word) {
//    for (int i = 0; i < word.length() / 2; i++) {
//        if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
//            return false;
//        }
//    }
//    return true;
//}
//
//
//
//
//
//
//
////Обработка имен
//String[] names = {"alice", "BOB", "  Charlie  ", "david123", "Eva", "FRANK", "", "grace"};
//int count = 0;
//
//        for(int i = 0; i < names.length; i++){
//String name = names[i].trim();
////System.out.println(name);
//            if(name.length() == 0){
//        System.out.println("Пустое имя пропущено");
//            } else {
//boolean hasDigit = false;
//                for(int j = 0; j < name.length(); j++){
//char ch = name.charAt(j);
//                    if(ch >= '0' && ch <= '9'){
//hasDigit = true;
//        }
//        }
//        if(hasDigit == true){
//        System.out.println("ОШИБКА: имеются цифры");
//                }else {
//String result = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
//                    System.out.println(result + "Ok");
//count++;
//        }
//
//        }
//
//        }
//        System.out.println("валидных имен" + count);
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//

////        ⭐ Задание со звёздочкой
////        Добавь второй массив char[] letterGrades и заполни его буквенными оценками по шкале:
////        90–100 → A;
////        75–89 → B;
////        60–74 → C;
////        ниже 60 → F.
//
//
////        for (int i = 0; i < numbers.length; i++){
////            int[] arr = numbers[i];
////            System.out.println("first layer");
////            for (int j = 0; j < arr.length; j++){
////                System.out.println(arr[j]);
////            }
////        }
