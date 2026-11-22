package Aim_KR2;

public class Main4 {
    //Продемонстрировать работу системы с 1 объектом класса Белочка,
    // 1 Деревом и массивом из 15 орехов

    public static void main(String[] args) {
        Tree tree = new Tree();
        Nut[] nuts = tree.growNuts(15);
        Squirrel squirrel = new Squirrel();
        squirrel.gatherNuts(nuts);

    }

    //  Создать класс Орешек с полем вес. Все орешки создаются с весом 12.5. Изменить вес ореха нельзя.
    static class Nut {
        private final double weight = 12.5;
        public double getWeight() {
            return weight;
        }
    }
    //  Создать класс Дерево, у которого есть метод ВыраститьМассивОрехов. done
    //  Параметр метода это количество, результат - массив Орешков.
    static class Tree {
        public Nut[] growNuts(int count) {
            Nut[] nuts = new Nut[count];
            for (int i = 0; i < count; i++) {
                nuts[i] = new Nut();
            }
            return nuts;
        }
    }

    static class Squirrel {
        // Создать класс Белочка, у которой есть метод собирания орехов из массива, выращенного деревом.
//Белочка перебирает каждый орешек в массиве, говорит "ура, еще орех!" и суммирует вес всех найденных орехов.
//В итоге она гордо сообщает, какой общий вес она насобирала.
        public double gatherNuts(Nut[] nuts) {
            double summa = 0;
            for (int i = 0; i < nuts.length; i++) {
                summa += nuts[i].getWeight();
                IO.println("ура, еще орех!");
            }
            IO.println("Общий вес: " + summa);
            return summa;
        }

    }

}

