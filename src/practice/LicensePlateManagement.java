package practice;

import java.util.Scanner;

public class LicensePlateManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] licensePlates = new String[100];
        int count = 0;
        int choice = 0;

        String plateRegex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

        do {
            System.out.println("\n******************** QUẢN LÝ BIỂN SỐ XE ********************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên từ 1 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển xe muốn thêm: ");
                    int n = Integer.parseInt(scanner.nextLine());

                    for (int i = 0; i < n; i++) {
                        while (true) {
                            System.out.print("Nhập biển số xe thứ " + (count + 1) + " (VD: 30F-123.45): ");
                            String inputPlate = scanner.nextLine().trim().toUpperCase();

                            if (inputPlate.matches(plateRegex)) {
                                licensePlates[count] = inputPlate;
                                count++;
                                break;
                            } else {
                                System.out.println("Biển số không hợp lệ! Định dạng chuẩn phải là 2 số, 1 chữ hoa, dấu '-', 3 số, dấu '.', 2 số.");
                            }
                        }
                    }
                    System.out.println("Đã thêm thành công các biển số xe hợp lệ!");
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách hiện tại đang trống!");
                    } else {
                        System.out.println("--- DANH SÁCH BIỂN SỐ XE ---");
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + licensePlates[i]);
                        }
                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("Danh sách trống, không có dữ liệu để tìm kiếm!");
                    } else {
                        System.out.print("Nhập chính xác biển số xe cần tìm kiếm: ");
                        String searchKey = scanner.nextLine().trim().toUpperCase();
                        boolean isFound = false;

                        for (int i = 0; i < count; i++) {
                            if (licensePlates[i].equals(searchKey)) {
                                System.out.println("Tìm thấy biển số xe '" + searchKey + "' tại vị trí index số: " + i);
                                isFound = true;
                                break;
                            }
                        }
                        if (!isFound) {
                            System.out.println("Biển số xe '" + searchKey + "' không tồn tại trên hệ thống.");
                        }
                    }
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.print("Nhập mã tỉnh cần lọc (Ví dụ: 29, 30, 51...): ");
                        String provinceCode = scanner.nextLine().trim();

                        StringBuilder resultBuilder = new StringBuilder();
                        int matchCount = 0;

                        for (int i = 0; i < count; i++) {
                            if (licensePlates[i].startsWith(provinceCode)) {
                                resultBuilder.append("- ").append(licensePlates[i]).append("\n");
                                matchCount++;
                            }
                        }

                        if (matchCount > 0) {
                            System.out.println("Tìm thấy " + matchCount + " biển số thuộc mã tỉnh " + provinceCode + ":");
                            System.out.print(resultBuilder.toString());
                        } else {
                            System.out.println("Không tìm thấy bất kỳ biển số nào thuộc mã tỉnh " + provinceCode);
                        }
                    }
                    break;
                case 5:
                    if (count < 2) {
                        System.out.println("Số lượng phần tử quá ít, không cần sắp xếp!");
                    } else {
                        for (int i = 0; i < count - 1; i++) {
                            for (int j = 0; j < count - i - 1; j++) {
                                if (licensePlates[j].compareTo(licensePlates[j + 1]) > 0) {
                                    String temp = licensePlates[j];
                                    licensePlates[j] = licensePlates[j + 1];
                                    licensePlates[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Đã hoàn tất sắp xếp danh sách biển số xe tăng dần. Chọn chức năng số 2 để xem");
                    }
                    break;

                case 6:
                    System.out.println("Đã thoát chương trình quản lý. Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn sai danh mục menu! Vui lòng chọn từ 1 đến 6.");
            }
        } while (choice != 6);
    }
}
