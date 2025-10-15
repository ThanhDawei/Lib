import java.io.*;
import java.util.*;

// ============ INTERFACE ============
interface IManageable {
    void displayInfo();
    String toFileString();
}

// ============ LỚP CƠ SỞ TRỪU TƯỢNG ============
abstract class Item implements IManageable {
    private String itemId;
    private String title;
    private String author;
    private int year;
    private boolean isBorrowed;
    
    public Item(String itemId, String title, String author, int year) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isBorrowed = false;
    }
    
    // Getter và Setter
    public String getItemId() {
        return itemId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public boolean isBorrowed() {
        return isBorrowed;
    }
    
    public void setBorrowed(boolean borrowed) {
        this.isBorrowed = borrowed;
    }
    
    // Phương thức trừu tượng
    public abstract void displayInfo();
    public abstract double calculateLateFee(int daysLate);
}

// ============ LỚP SÁCH ============
class Book extends Item {
    private int pages;
    
    public Book(String itemId, String title, String author, int year, int pages) {
        super(itemId, title, author, year);
        this.pages = pages;
    }
    
    public int getPages() {
        return pages;
    }
    
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[SÁCH] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Số trang: " + pages);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 5000; // 5000đ/ngày
    }
    
    @Override
    public String toFileString() {
        return String.format("BOOK|%s|%s|%s|%d|%d|%b", 
            getItemId(), getTitle(), getAuthor(), getYear(), pages, isBorrowed());
    }
}

// ============ LỚP TẠP CHÍ ============
class Magazine extends Item {
    private int issue;
    
    public Magazine(String itemId, String title, String author, int year, int issue) {
        super(itemId, title, author, year);
        this.issue = issue;
    }
    
    public int getIssue() {
        return issue;
    }
    
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[TẠP CHÍ] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Số phát hành: " + issue);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 3000; // 3000đ/ngày
    }
    
    @Override
    public String toFileString() {
        return String.format("MAGAZINE|%s|%s|%s|%d|%d|%b", 
            getItemId(), getTitle(), getAuthor(), getYear(), issue, isBorrowed());
    }
}

// ============ LỚP DVD ============
class DVD extends Item {
    private int duration;
    
    public DVD(String itemId, String title, String author, int year, int duration) {
        super(itemId, title, author, year);
        this.duration = duration;
    }
    
    public int getDuration() {
        return duration;
    }
    
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[DVD] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Đạo diễn: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Thời lượng: " + duration + " phút");
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10000; // 10000đ/ngày
    }
    
    @Override
    public String toFileString() {
        return String.format("DVD|%s|%s|%s|%d|%d|%b", 
            getItemId(), getTitle(), getAuthor(), getYear(), duration, isBorrowed());
    }
}

// ============ LỚP BÁOÁ ============
class Newspaper extends Item {
    private String publicationDate;
    
    public Newspaper(String itemId, String title, String author, int year, String publicationDate) {
        super(itemId, title, author, year);
        this.publicationDate = publicationDate;
    }
    
    public String getPublicationDate() {
        return publicationDate;
    }
    
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[BÁO] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Nhà xuất bản: " + getAuthor());
        System.out.println("Năm: " + getYear());
        System.out.println("Ngày phát hành: " + publicationDate);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 2000; // 2000đ/ngày
    }
    
    @Override
    public String toFileString() {
        return String.format("NEWSPAPER|%s|%s|%s|%d|%s|%b", 
            getItemId(), getTitle(), getAuthor(), getYear(), publicationDate, isBorrowed());
    }
}

// ============ LỚP SÁCH ĐIỆN TỬ ============
class EBook extends Item {
    private double fileSize; // MB
    private String format; // PDF, EPUB, MOBI
    
    public EBook(String itemId, String title, String author, int year, double fileSize, String format) {
        super(itemId, title, author, year);
        this.fileSize = fileSize;
        this.format = format;
    }
    
    public double getFileSize() {
        return fileSize;
    }
    
    public String getFormat() {
        return format;
    }
    
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[SÁCH ĐIỆN TỬ] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.printf("Dung lượng: %.2f MB\n", fileSize);
        System.out.println("Định dạng: " + format);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 3500; // 3500đ/ngày
    }
    
    @Override
    public String toFileString() {
        return String.format("EBOOK|%s|%s|%s|%d|%.2f|%s|%b", 
            getItemId(), getTitle(), getAuthor(), getYear(), fileSize, format, isBorrowed());
    }
}

// ============ LỚP QUẢN LÝ THƯ VIỆN ============
class Library {
    private static ArrayList<Item> items = new ArrayList<>();
    
    public static void addItem(Item item) {
        items.add(item);
        System.out.println("✓ Đã thêm: " + item.getTitle());
    }
    
    public static boolean removeItem(String itemId) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                items.remove(item);
                System.out.println("✓ Đã xóa tài liệu ID: " + itemId);
                return true;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }
    
    public static Item findItem(String itemId) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                return item;
            }
        }
        return null;
    }
    
    public static ArrayList<Item> searchByTitle(String title) {
        ArrayList<Item> results = new ArrayList<>();
        String titleLower = title.toLowerCase();
        for (Item item : items) {
            if (item.getTitle().toLowerCase().contains(titleLower)) {
                results.add(item);
            }
        }
        return results;
    }
    
    public static void displayAll() {
        if (items.isEmpty()) {
            System.out.println("\n⚠ Thư viện đang trống!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DANH SÁCH TÀI LIỆU THƯ VIỆN (Tổng: " + items.size() + ")");
        System.out.println("=".repeat(60));
        for (Item item : items) {
            item.displayInfo();
        }
    }
    
    public static boolean borrowItem(String itemId) {
        Item item = findItem(itemId);
        if (item != null) {
            if (!item.isBorrowed()) {
                item.setBorrowed(true);
                System.out.println("✓ Đã mượn: " + item.getTitle());
                return true;
            } else {
                System.out.println("✗ Tài liệu đã được mượn!");
                return false;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }
    
    public static boolean returnItem(String itemId, int daysLate) {
        Item item = findItem(itemId);
        if (item != null) {
            if (item.isBorrowed()) {
                item.setBorrowed(false);
                double fee = daysLate > 0 ? item.calculateLateFee(daysLate) : 0;
                System.out.println("✓ Đã trả: " + item.getTitle());
                if (fee > 0) {
                    System.out.printf("⚠ Phí phạt trễ %d ngày: %.0fđ\n", daysLate, fee);
                }
                return true;
            } else {
                System.out.println("✗ Tài liệu chưa được mượn!");
                return false;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }
    
    public static boolean saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Item item : items) {
                writer.println(item.toFileString());
            }
            System.out.println("✓ Đã lưu " + items.size() + " tài liệu vào " + filename);
            return true;
        } catch (IOException e) {
            System.out.println("✗ Lỗi khi lưu file: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            items.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 7) continue;
                
                String type = parts[0];
                String itemId = parts[1];
                String title = parts[2];
                String author = parts[3];
                int year = Integer.parseInt(parts[4]);
                int extra = Integer.parseInt(parts[5]);
                boolean borrowed = Boolean.parseBoolean(parts[6]);
                
                Item item = null;
                switch (type) {
                    case "BOOK":
                        item = new Book(itemId, title, author, year, extra);
                        break;
                    case "MAGAZINE":
                        item = new Magazine(itemId, title, author, year, extra);
                        break;
                    case "DVD":
                        item = new DVD(itemId, title, author, year, extra);
                        break;
                    case "NEWSPAPER":
                        item = new Newspaper(itemId, title, author, year, parts[5]);
                        break;
                    case "EBOOK":
                        double fileSize = Double.parseDouble(parts[5]);
                        String format = parts[6];
                        item = new EBook(itemId, title, author, year, fileSize, format);
                        borrowed = Boolean.parseBoolean(parts[7]);
                        break;
                }
                
                if (item != null) {
                    item.setBorrowed(borrowed);
                    items.add(item);
                }
            }
            System.out.println("✓ Đã đọc " + items.size() + " tài liệu từ " + filename);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("⚠ File " + filename + " không tồn tại!");
            return false;
        } catch (IOException e) {
            System.out.println("✗ Lỗi khi đọc file: " + e.getMessage());
            return false;
        }
    }
}

// ============ CHƯƠNG TRÌNH CHÍNH ============
public class LibraryManagement {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void clearScreen() {
                try {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                } catch (Exception e) {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                }
        System.out.println();
    }
    public static void pause() {
        System.out.print("\nNhấn Enter để tiếp tục...");
        scanner.nextLine();
    }
    public static void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   HỆ THỐNG QUẢN LÝ THƯ VIỆN");
        System.out.println("=".repeat(60));
        System.out.println("1. Thêm tài liệu mới");
        System.out.println("2. Xóa tài liệu");
        System.out.println("3. Tìm kiếm tài liệu");
        System.out.println("4. Hiển thị tất cả tài liệu");
        System.out.println("5. Mượn tài liệu");
        System.out.println("6. Trả tài liệu");
        System.out.println("7. Lưu vào file");
        System.out.println("8. Đọc từ file");
        System.out.println("0. Thoát");
        System.out.println("=".repeat(60));
    }
    
    public static void addItemMenu() {
        clearScreen();
        System.out.println("\n--- THÊM TÀI LIỆU MỚI ---");
        System.out.println("1. Thêm sách");
        System.out.println("2. Thêm tạp chí");
        System.out.println("3. Thêm DVD");
        System.out.println("4. Thêm báo");
        System.out.println("5. Thêm sách điện tử");
        System.out.print("Chọn loại tài liệu: ");
        String choice = scanner.nextLine();
        
        if (!choice.matches("[1-5]")) {
            System.out.println("✗ Lựa chọn không hợp lệ!");
            return;
        }
        
        System.out.print("Nhập mã tài liệu: ");
        String itemId = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String title = scanner.nextLine();
        System.out.print("Nhập tác giả/đạo diễn/nhà xuất bản: ");
        String author = scanner.nextLine();
        System.out.print("Nhập năm xuất bản: ");
        int year = Integer.parseInt(scanner.nextLine());
        
        Item item = null;
        switch (choice) {
            case "1":
                System.out.print("Nhập số trang: ");
                int pages = Integer.parseInt(scanner.nextLine());
                item = new Book(itemId, title, author, year, pages);
                break;
            case "2":
                System.out.print("Nhập số phát hành: ");
                int issue = Integer.parseInt(scanner.nextLine());
                item = new Magazine(itemId, title, author, year, issue);
                break;
            case "3":
                System.out.print("Nhập thời lượng (phút): ");
                int duration = Integer.parseInt(scanner.nextLine());
                item = new DVD(itemId, title, author, year, duration);
                break;
            case "4":
                System.out.print("Nhập ngày phát hành (dd/MM/yyyy): ");
                String pubDate = scanner.nextLine();
                item = new Newspaper(itemId, title, author, year, pubDate);
                break;
            case "5":
                System.out.print("Nhập dung lượng file (MB): ");
                double fileSize = Double.parseDouble(scanner.nextLine());
                System.out.print("Nhập định dạng (PDF/EPUB/MOBI): ");
                String format = scanner.nextLine();
                item = new EBook(itemId, title, author, year, fileSize, format);
                break;
        }
        
        if (item != null) {
            Library.addItem(item);
        }
    }
    
    public static void searchMenu() {
        clearScreen();
        System.out.println("\n--- TÌM KIẾM TÀI LIỆU ---");
        System.out.println("1. Tìm theo mã");
        System.out.println("2. Tìm theo tên");
        System.out.print("Chọn phương thức tìm kiếm: ");
        String choice = scanner.nextLine();
        
        if (choice.equals("1")) {
            System.out.print("Nhập mã tài liệu: ");
            String itemId = scanner.nextLine();
            Item item = Library.findItem(itemId);
            if (item != null) {
                item.displayInfo();
            } else {
                System.out.println("✗ Không tìm thấy tài liệu!");
            }
        } else if (choice.equals("2")) {
            System.out.print("Nhập từ khóa tìm kiếm: ");
            String title = scanner.nextLine();
            ArrayList<Item> results = Library.searchByTitle(title);
            if (!results.isEmpty()) {
                System.out.println("\n✓ Tìm thấy " + results.size() + " kết quả:");
                for (Item item : results) {
                    item.displayInfo();
                }
            } else {
                System.out.println("✗ Không tìm thấy kết quả nào!");
            }
        } else {
            System.out.println("✗ Lựa chọn không hợp lệ!");
        }
    }
    
    public static void main(String[] args) {
        // Thêm dữ liệu mẫu
        Library.addItem(new Book("B001", "Lập trình Java", "Nguyễn Văn A", 2023, 450));
        Library.addItem(new Magazine("M001", "Khoa học máy tính", "Trần Thị B", 2024, 15));
        Library.addItem(new DVD("D001", "Học lập trình cơ bản", "Lê Văn C", 2023, 120));
        Library.addItem(new Newspaper("N001", "Tuổi Trẻ", "Báo Tuổi Trẻ", 2024, "08/10/2024"));
        Library.addItem(new EBook("E001", "Học Python trong 21 ngày", "Phạm Văn D", 2023, 15.5, "PDF"));
        
        while (true) {
            clearScreen();
            displayMenu();
            System.out.print("\nNhập lựa chọn: ");
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    addItemMenu();
                    pause();
                    break;
                case "2":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu cần xóa: ");
                    String removeId = scanner.nextLine();
                    Library.removeItem(removeId);
                    pause();
                    break;
                case "3":
                    searchMenu();
                    pause();
                    break;
                case "4":
                    clearScreen();
                    Library.displayAll();
                    pause();
                    break;
                case "5":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu muốn mượn: ");
                    String borrowId = scanner.nextLine();
                    Library.borrowItem(borrowId);
                    pause();
                    break;
                case "6":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu muốn trả: ");
                    String returnId = scanner.nextLine();
                    System.out.print("Nhập số ngày trễ hạn (0 nếu đúng hạn): ");
                    int daysLate = Integer.parseInt(scanner.nextLine());
                    Library.returnItem(returnId, daysLate);
                    pause();
                    break;
                case "7":
                    clearScreen();
                    System.out.print("Nhập tên file (Enter để dùng library.txt): ");
                    String saveFile = scanner.nextLine();
                    if (saveFile.isEmpty()) saveFile = "library.txt";
                    Library.saveToFile(saveFile);
                    pause();
                    break;
                case "8":
                    clearScreen();
                    System.out.print("Nhập tên file (Enter để dùng library.txt): ");
                    String loadFile = scanner.nextLine();
                    if (loadFile.isEmpty()) loadFile = "library.txt";
                    Library.loadFromFile(loadFile);
                    pause();
                    break;
                case "0":
                    clearScreen();
                    System.out.println("\n👋 Cảm ơn bạn đã sử dụng hệ thống!");
                    scanner.close();
                    return;
                default:
                    System.out.println("✗ Lựa chọn không hợp lệ!");
                    pause();
            }
        }
    }
}