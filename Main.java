package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filename = "src/input.txt";
        ExecutionProfiler profiler = new ExecutionProfiler();

        try (Scanner scanner = new Scanner(new File(filename))) {
            profiler.start();
            Logger.info("Начало чтения данных из файла.");

            int s = scanner.nextInt();
            int n = scanner.nextInt();

            int[] files = new int[n];
            for (int i = 0; i < n; i++) {
                files[i] = scanner.nextInt();
            }

            profiler.stopAndReport("Чтение данных");

            profiler.start();
            Arrays.sort(files);
            profiler.stopAndReport("Сортировка массива");

            profiler.start();
            int sum = 0;
            int count = 0;

            for (int i = 0; i < n; i++) {
                if (sum + files[i] <= s) {
                    sum += files[i];
                    count++;
                } else {
                    break;
                }
            }

            int maxFile = 0;
            if (count == n) {
                maxFile = files[n - 1];
            } else {
                sum -= files[count - 1];
                int remainingSpace = s - sum;

                for (int i = n - 1; i >= count - 1; i--) {
                    if (files[i] <= remainingSpace) {
                        maxFile = files[i];
                        break;
                    }
                }
            }
            profiler.stopAndReport("Поиск решения");

            Logger.info("Алгоритм успешно завершен. рзультат:");
            System.out.println(count + " " + maxFile);

        } catch (FileNotFoundException e) {
            Logger.error("Файл " + filename + " не найден на диске");
        } catch (InputMismatchException e) {
            Logger.error("Ошибка формата данных. Файл должен содержать только целые числа");
        }
    }
}