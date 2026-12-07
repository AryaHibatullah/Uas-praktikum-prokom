import java.util.Scanner;

public class uas {
    
    static int kegagalan = 0;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("");
        System.out.println(" ____  _          _ _       _       ____                           \r\n" + //
                        "/ ___|| |__   ___(_) | __ _( )___  |  _ \\ _ __ ___  __ _ _ __ ___  \r\n" + //
                        "\\___ \\| '_ \\ / _ \\ | |/ _` |// __| | | | | '__/ _ \\/ _` | '_ ` _ \\ \r\n" + //
                        " ___) | | | |  __/ | | (_| | \\__ \\ | |_| | | |  __/ (_| | | | | | |\r\n" + //
                        "|____/|_| |_|\\___|_|_|\\__,_| |___/ |____/|_|  \\___|\\__,_|_| |_| |_|");
        System.out.println("");
        System.out.println(" _     ____  _             _   \r\n" + //
                        "/ |   / ___|| |_ __ _ _ __| |_ \r\n" + //
                        "| |   \\___ \\| __/ _` | '__| __|\r\n" + //
                        "| |_   ___) | || (_| | |  | |_ \r\n" + //
                        "|_(_) |____/_\\__\\__,_|_|_  \\__|\r\n" + //
                        "|___ \\    | ____|_  _(_) |_    \r\n" + //
                        "  __) |   |  _| \\ \\/ / | __|   \r\n" + //
                        " / __/ _  | |___ >  <| | |_    \r\n" + //
                        "|_____(_) |_____/_/\\_\\_|\\__|   ");
        System.out.println("");
        System.out.print("Input (1/2): ");
        int pilihan = input.nextInt();

        do {
            if (pilihan == 1) {
                System.out.println("You have selected START.");
                break;
            } else if (pilihan == 2) {
                System.out.println("You have selected EXIT.");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
                System.out.print("Input (1/2): ");
                pilihan = input.nextInt();
            }
        } while (true);

        System.out.println("");
        System.out.println("Royal Palace, New York | 11.30 PM");
        System.out.println("*Sheila baru saja menyelesaikan seluruh kegiatan kerajaan hari itu. Buku-buku diplomasi dan dokumen politik masih memenuhi meja belajarnya. Setelah seharian menghadiri berbagai pertemuan, ia akhirnya kembali ke kamarnya.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine(); 
        input.nextLine();
        System.out.println("Sheila: 'Huft... Hari yang sangat melelahkan' ");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine(); 
        System.out.println("Sheila meletakkan mahkota kecilnya di atas meja, kemudian mengganti pakaiannya dengan piyama. Ia berjalan menuju tempat tidur dan merebahkan tubuhnya.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine(); 
        System.out.println("Sheila: 'Andai saja aku bisa terbebas dari semua tanggung jawab ini, meskipun hanya untuk sementara...' ");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine(); 
        System.out.println("Sheila menarik selimutnya, memejamkan mata, dan perlahan tertidur. ");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();
        System.out.println("Tanpa disadarinya, malam itu akan menjadi awal dari petualangan yang tidak pernah ia bayangkan sebelumnya.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine(); 
        System.out.println("");
        System.out.println("");
        System.out.println("");

        boolean pintu1 = false;
        boolean pintu2 = false;
        boolean pintu3 = false;
        boolean pintu4 = false;

        int selesai = 0;

        System.out.println("Sheila terbangun di dunia yang asing, dan ia melihat 4 pintu yang masing masing ada tulisan, pintu mana yang akan Sheila pilih?");

        do {
            if (selesai > 0 || kegagalan > 0) {
                System.out.println("\nSheila terbangun lagi di dunia aneh dan melihat 4 pintu kembali.");
            }
            if (kegagalan > 0) {
                System.out.println("Jumlah kegagalan saat ini: " + kegagalan + "/3");
            }

            if (pintu1) {
                System.out.println("PINTU 1: Bahasa Inggris (terkunci)");
            } else {
                System.out.println("PINTU 1: Bahasa Inggris");
            }

            if (pintu2) {
                System.out.println("PINTU 2: Fisika (terkunci)");
            } else {
                System.out.println("PINTU 2: Fisika");
            }

            if (pintu3) {
                System.out.println("PINTU 3: Matematika (terkunci)");
            } else {
                System.out.println("PINTU 3: Matematika");
            }

            if (pintu4) {
                System.out.println("PINTU 4: Sejarah (terkunci)");
            } else {
                System.out.println("PINTU 4: Sejarah");
            }

            System.out.print("Input (1-4): ");
            int milih = input.nextInt();
            input.nextLine();

            int gagalSebelum = kegagalan;

            switch (milih) {
                case 1:
                    if (pintu1) {
                        System.out.println("Pintu di kunci, pilih yang lain.");
                    } else {
                        aryak();
                        if (kegagalan == gagalSebelum) {
                            pintu1 = true;
                            selesai++;
                        } else {
                            System.out.println("Kegagalan + 1 (Total kegagalan: " + kegagalan + "/3)");
                        }
                    }
                    break;
                case 2:
                    if (pintu2) {
                        System.out.println("Pintu di kunci, pilih yang lain.");
                    } else {
                        Sandy();
                        if (kegagalan == gagalSebelum) {
                            pintu2 = true;
                            selesai++;
                        } else {
                            System.out.println("Kegagalan + 1 (Total kegagalan: " + kegagalan + "/3)");
                        }
                    }
                    break;
                case 3:
                    if (pintu3) {
                        System.out.println("Pintu di kunci, pilih yang lain.");
                    } else {
                        tsalisah();
                        if (kegagalan == gagalSebelum) {
                            pintu3 = true;
                            selesai++;
                        } else {
                            System.out.println("Kegagalan + 1 (Total kegagalan: " + kegagalan + "/3)");
                        }
                    }
                    break;
                case 4:
                    if (pintu4) {
                        System.out.println("Pintu di kunci, pilih yang lain.");
                    } else {
                        adel();
                        if (kegagalan == gagalSebelum) {
                            pintu4 = true;
                            selesai++;
                        } else {
                            System.out.println("Kegagalan + 1 (Total kegagalan: " + kegagalan + "/3)");
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        } while (selesai < 4 && kegagalan < 3);

        if (kegagalan >= 3) {
            System.out.println("\n=============================================================");
            System.out.println("              LOST IN THE DREAM (BAD ENDING)                 ");
            System.out.println("=============================================================");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Setelah gagal menyelesaikan seluruh petualangannya, Sheila perlahan kehilangan kesadaran di dunia mimpi. Segala sesuatu di sekelilingnya mulai menghilang hingga akhirnya menjadi gelap.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila kemudian terbangun di kamar tidurnya. Ia duduk terdiam di tepi tempat tidur, mencoba mengingat kembali kejadian dalam mimpinya.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila: 'Apa itu tadi... cuma mimpi?'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila menoleh ke arah meja belajarnya. Tumpukan dokumen kerajaan masih menunggu untuk diselesaikan. Semua tanggung jawab yang selama ini membebaninya masih sama.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila: 'Bahkan di dalam mimpi pun, aku tetap nggak bisa bebas...'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Tak lama kemudian, kedua orang tuanya memasuki kamar.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Queen: 'Sheila, kamu baik-baik saja?'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila: 'Aku nggak apa-apa, Ibu. Cuma sedikit lelah.'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("King: 'Kalau begitu, istirahatlah. Besok masih banyak hal yang harus kamu kerjakan.'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila: 'Iya, Ayah...'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Kedua orang tuanya meninggalkan kamar. Sheila kembali sendirian, sementara perasaannya masih belum tersampaikan.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("\n[SCREEN FADES TO BLACK]");
            System.out.println("'Tidak semua mimpi memberikan jalan keluar yang kita harapkan.'");
            System.out.println("\nTHE DREAM ENDS — BUT THE STORY CONTINUES.");

        } else {
            System.out.println("\n=============================================================");
            System.out.println("              A DREAM TO REMEMBER (GOOD ENDING)              ");
            System.out.println("=============================================================");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Setelah seluruh petualangannya berakhir, Sheila perlahan membuka mata. Ia kembali berada di kamar tidurnya.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Sheila terbangun dan duduk di tepi tempat tidur. Ia mengingat kembali seluruh kejadian dalam mimpinya, termasuk kenyataan bahwa orang-orang yang ditemuinya ternyata adalah orang-orang dari kehidupan nyata.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Tak lama kemudian, kedua orang tuanya menghampiri Sheila. Mereka akhirnya menyadari bahwa selama ini putri mereka menyimpan begitu banyak tekanan.");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Queen: 'We're so sorry, baby.'");
            System.out.println("  > enter untuk melanjutkan...");
            input.nextLine();

            System.out.println("Untuk pertama kalinya, Sheila merasa bahwa dirinya benar-benar didengarkan.");
            System.out.println("\n=============================================================");
            System.out.println("                          THE END                            ");
            System.out.println("=============================================================");
        }
    }

    //           METHOD                         

    public static void aryak() {
        String jawaban;
        int attempt = 0;
        System.out.print("");
        System.out.println("░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░          ░░\r\n" +
                        "▒░░░░░░░░░░░░░░ ░░░░░░░░░░░░░░░░░▒█▓▒░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ ░ ░░░░░░░░░\r\n" +
                        "░░▒▒▒░▒▒░░░▒▒░ ░ ░░░░░░░░░░░░░░▒█▓▓▒▒▒▒░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "░░░░▒░░░░▒▒▒▒ ▒▒░ ▒▒▒▒▒▒▒▒▒▒▒░░▓▓▓▓▒░░░░░░░░░░░░░░░░░░░░░░░░░░░░   ░░░░░░░░░░░░░░░░░░░░░░░░░░ ░░░░░░\r\n" +
                        "░░░░▒▒▒▒▒▒▒▒ ░▒▒▒░ ▒▒▒▒▒▒▒▒▒▒▒▒▓  ▒   ░░░░░░░░░░░░░░░░░░░░░░░░░     ░░░░░░░░░░░░░▒░░░░░░░░░  ░░░ ░░░\r\n" +
                        "░░░▒▒▒▒▒▒▒░ ░▒▒▒▒▒░ ░▒▒▒▒▒▒▒▒▒▓░ ▒░    ░▒░░░░░░░░░░░░░░░░░░░▒░░░▒▒░  ░▒▒▒▒▒▒▒▒▒▒▒░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▒▒▒▒▒▒▒▒   ░▒▒▒▒▒▒▒   ░▒▒▒▒▒▒▒    ░     ░▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒░░▒▒▒░░ ░░░░░░░▒▒▒▒░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▒▒▒▒▒▒▒▒▒░ ░▒▒▒▒▒▒▒░ ░▒▒▒▒▒▒░  ░░ ░░░       ░░░░▒▒▒▒░░░░▒▒▒▒░ ▒▒░░░░░░░░░░░░░▒▒░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒░▒▒▒▒▒▒░    ▒░░░░░░░ ░░░░░░░ ░▒▒▒▒░░░▒▒▒░▒ ░         ░░░▒▒░░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▓▓▓▓▓▓▒░░▒▓▓▓▓▓▓▓▓▓▒▒▓▓▓▓▓▓▓▓▒░ ░▒░░     ░░  ░░░░░▒▒░░░░░░░      ░   ░░░░░░░▒░░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▓▓▓▓▓▓▒▒░▒▓▓▓▓▓▓▓▓▓░░▓▓▓▓▓▓░▓▓▓▒░░░░░░       ░░▒  ▒▒░░░▒░            ░░░▒▒▒▒▒░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "▓▓▓▓▓▒░░░░▒▓▒▒▒▓▓▓▒░░▒▓▓▓▓▓▒▓▓▒░░░░▒▒       ░░▒░▒ ░▒▒▒▒▒             ░░░░░░▒▒░░░░▒░░░░░░░░░░░░░░░░\r\n" +
                        "▒▒▒▒▒▒░░░░▒▒▒▒▒▒▒▒░░░▒▒▒▒▒▓▒░░░▒▒▒░░░▒░░    ░░▒▒▒░ ░░░▒       ░░       ░░░░▒▒░▒░░▒░░░░░░░░░░░░░░░░\r\n" +
                        "▒▒▒▒▒▒░░░░▒▒▒░░░▒▒░░░░░░░▒▓▒░▓▒▓▒▒▒░▒░░░░░   ░▒▒░░░░▒▒░░                ▒▒▒░░░░░░░░░░░░░░░░░░░░░░\r\n" +
                        "░▒▒░░░░░░░░░░░░░░▒▒▒░░░░░▒▒▒░░░▒▒░░           ░░░   ░░    ░             ░▒▒▒▒▒▒░░░░░░░░░░░░░░░░░░\r\n" +
                        "░░░░░░░░░░░░░░░░░░░░░░░░▒▒░ ▒▒▒░░░░░░         ░▒░░  ░    ░░░             ▒▒░▒░░░░░░░░░▒░░░░░░░░▒\r\n" +
                        "  ░░░░░░░░░░░░░░░░░░░░░░▒░  ░▒░░░░░░          ░░░░  ░░   ░░░░             ░░░░░░░▒░░░░░░░░░▒▒▒░\r\n" +
                        "         ░░░░░░░░░░░░░░▒▒░  ░░░░░░░           ░░░   ░░░  ░ ░               ░░░░░▒▒░░░░░░░░░░░░░\r\n" +
                        "         ░░░░░░░░░░░░░░▒   ▒▓▓▓░▒▒░▒░░        ░░░   ░░░ ░░░                ░░░░░░░░░░░▒▒░░░░░░\r\n" +
                        "         ░░░░░░░░░░░░░▒▒░░░▒▓▓▓░▒▒▒▒▒░░     ░▓▒      ░  ░░       ░          ░░░░░░░░░░░░░░░░░░░\r\n" +
                        "         ░░░░░░░░░░░░░▒░░░░▓▓▓▒░▒▒▒░░░░░░  ░░▒░░░    ░  ░░               ░   ░░░░░░░░░░░░░░░▒▒░\r\n" +
                        "          ░░░░░░░░░░░░░░░░░▓░░▒░░░  ░▒░░░░░ ░        ░  ░░               ░░   ░░░░░░░░░░░░░░▒▒▒\r\n" +
                        "                ░░░░░░░░░░▒▒░▒▒▒▒▒  ░▒░░░░░░░ ░                          ░░░░ ░░    ░░      ░░░\r\n" +
                        "                  ░░    ░░▓▒░▒▒▒▒░  ░░░░░░░░░░░     ░░░░         ░          ░░   ░░    ░    ░░░\r\n" +
                        "                 ░░  ░ ░░░▓▒░▒▒▒▒░   ░░░░░░░░░    ░░░            ░          ░░░   ░░    ░░   ░░\r\n" +
                        "                     ░░░ ▒▒░  ░░░    ░░░░░░░░░   ░░░░  ░░░      ░░░          ░░");
        System.out.println("");
        System.out.println("                                                                                                                                    \r\n" +
                        " ▄▄▄▄▄▄▄ ▄▄              ▄▄       ▄         ▄▄▄▄▄▄▄                      ▄▄                                                         \r\n" +
                        "█████▀▀▀ ██          ▀▀  ██       ▀        ███▀▀▀▀▀                      ██                                                         \r\n" +
                        " ▀████▄  ████▄ ▄█▀█▄ ██  ██  ▀▀█▄  ▄█▀▀▀   ███      ████▄ ▄█▀█▄ ▄█▀█▄ ▄████                                                         \r\n" +
                        "   ▀████ ██ ██ ██▄█▀ ██  ██ ▄█▀██  ▀███▄   ███      ██ ▀▀ ██▄█▀ ██▄█▀ ██ ██                                                         \r\n" +
                        "███████▀ ██ ██ ▀█▄▄▄ ██▄ ██ ▀█▄██  ▄▄▄█▀   ▀███████ ██    ▀█▄▄▄ ▀█▄▄▄ ▀████                                                         \r\n" +
                        "                                                                                                                                    \r\n" +
                        "                                                                                                                                    \r\n" +
                        "                                                                                                                                    \r\n" +
                        "▄▄▄▄▄▄▄▄▄ ▄▄            ▄▄▄      ▄▄▄                                      ▄▄▄▄▄     ▄▄    ▄▄▄▄▄▄▄                                   \r\n" +
                        "▀▀▀███▀▀▀ ██            ████▄  ▄████                                    ▄███████▄  ██    ███▀▀▀▀▀ ▀▀                                \r\n" +
                        "   ███    ████▄ ▄█▀█▄   ███▀████▀███ ▄█▀█▄ ███▄███▄ ▄███▄ ████▄ ██ ██   ███   ███ ▀██▀   ███▄▄    ██  ████▄ ▄█▀█▄ ████▄ ▀▀▀██ ▄█▀█▄ \r\n" +
                        "   ███    ██ ██ ██▄█▀   ███  ▀▀  ███ ██▄█▀ ██ ██ ██ ██ ██ ██ ▀▀ ██▄██   ███▄▄▄███  ██    ███▀▀    ██  ██ ▀▀ ██▄█▀ ██ ██   ▄█▀ ██▄█▀ \r\n" +
                        "   ███    ██ ██ ▀█▄▄▄   ███      ███ ▀█▄▄▄ ██ ██ ██ ▀███▀ ██     ▀██▀    ▀█████▀   ██    ███      ██▄ ██    ▀█▄▄▄ ██ ██ ▄██▄▄ ▀█▄▄▄ \r\n" +
                        "                                                                  ██                                                                \r\n" +
                        "                                                                ▀▀▀                                                                 ");
        System.out.println("Sheila berjalan menyusuri jalanan kota tua yang dipenuhi bangunan megah. Ia masih mencari jalan keluar dari dunia mimpi tersebut.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Saat melewati sebuah gang, seorang pria berpakaian elegan menghampirinya.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze: 'You seem lost, young lady.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila: 'Yes. I'm looking for a way out of this city.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze: 'Then perhaps I can help you. But first, I need your assistance.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze menunjukkan sebuah surat tua yang ditemukan di sebuah bangunan.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        // Question 1
        do {
            System.out.println("\nQuestion 1 — Vocabulary");
            System.out.println("What does 'Ancient' mean?");
            System.out.println("A. Modern");
            System.out.println("B. Kuno");
            System.out.println("C. Cepat");
            System.out.println("D. Indah");
            System.out.print("Jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("B")) {
                System.out.println("\nFirenze mengajak Sheila menuju sebuah menara tua di tengah kota.");
                System.out.println("Firenze: 'Well done. Follow me.'");
                System.out.println("  > enter untuk melanjutkan...");
                input.nextLine();
                break;
            } else {
                attempt++;
                System.out.println("\nFirenze: 'Not quite, Sheila. Take another look at the word and try again.'");
                System.out.println("*Terdengar langkah kaki penjaga kota mulai mendekat dari ujung gang. (Kesalahan: " + attempt + "/3)");
                if (attempt == 3) {
                    System.out.println("\nPara penjaga akhirnya menemukan mereka di gang sempit itu.");
                    System.out.println("Firenze: 'We ran out of time! Run, Sheila!'");
                    System.out.println("Kabut hitam tiba-tiba menyelimuti Sheila sebelum ia sempat melangkah. Dunia Firenze pun runtuh.");
                    System.out.println("  > enter untuk melanjutkan...");
                    input.nextLine();
                    kegagalan++;
                    return;
                }
            }
        } while (true);

        System.out.println("Di tengah perjalanan, mereka mendengar suara penjaga yang sedang mencari seseorang. Firenze mengajak Sheila bersembunyi di sebuah bangunan.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila: 'Why are they looking for you?'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze: 'Some people are afraid of the truth.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze kemudian memberikan sebuah pesan kepada Sheila.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        // Question 2
        do {
            System.out.println("\nQuestion 2 — Grammar");
            System.out.println("Choose the correct sentence.");
            System.out.println("A. He go to the tower yesterday.");
            System.out.println("B. He goes to the tower yesterday.");
            System.out.println("C. He went to the tower yesterday.");
            System.out.println("D. He going to the tower yesterday.");
            System.out.print("Jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("C")) {
                System.out.println("\nFirenze: 'Excellent! We have found the way to the tower. Follow me.'");
                System.out.println("  > enter untuk melanjutkan...");
                input.nextLine();
                break;
            } else {
                attempt++;
                System.out.println("\nFirenze: 'Not quite, Sheila. Remember, the sentence describes something that happened in the past. Try reading the choices again.'");
                System.out.println("*Pintu tempat persembunyian mereka mulai digedor dari luar. (Kesalahan: " + attempt + "/3)");
                if (attempt == 3) {
                    System.out.println("\nPintu persembunyian jebol dan para penjaga langsung mengepung ruangan.");
                    System.out.println("Firenze: 'It's too late... I'm sorry, Sheila.'");
                    System.out.println("Cahaya meredup dan bayangan gelap menarik Sheila keluar dari mimpi Firenze.");
                    System.out.println("  > enter untuk melanjutkan...");
                    input.nextLine();
                    kegagalan++;
                    return;
                }
            }
        } while (true);

        System.out.println("Firenze dan Sheila melanjutkan perjalanan menaiki tangga Menara.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sesampainya di puncak menara, Sheila melihat sebuah gerbang bercahaya di kejauhan.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila: 'Is that the way home?'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze: 'Perhaps. But before you leave, remember one thing.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze memberikan sebuah pesan terakhir.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        // Question 3
        do {
            System.out.println("\nQuestion 3 — Translation");
            System.out.println("Translate this sentence into Indonesian:");
            System.out.println("'Nothing is true, everything is permitted.'");
            System.out.println("A. Tidak ada yang benar, segala sesuatu diperbolehkan.");
            System.out.println("B. Semua orang benar, tidak ada yang diizinkan.");
            System.out.println("C. Tidak ada yang salah, semua orang bebas.");
            System.out.println("D. Segala sesuatu benar, tidak ada yang diperbolehkan.");
            System.out.print("Jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("A")) {
                System.out.println("\nFirenze: 'Your journey here is complete.'");
                System.out.println("  > enter untuk melanjutkan...");
                input.nextLine();
                break;
            } else {
                attempt++;
                System.out.println("\nFirenze: 'Think carefully, Sheila. The sentence means that not everything should be accepted as truth, and people have the freedom to question it. Try again.'");
                System.out.println("*Gerbang bercahaya di depan mereka mulai meredup perlahan. (Kesalahan: " + attempt + "/3)");
                if (attempt == 3) {
                    System.out.println("\nGerbang bercahaya itu tiba-tiba menutup dan menghilang sepenuhnya.");
                    System.out.println("Firenze: 'The path has closed. You must leave now, Sheila.'");
                    System.out.println("Puncak menara mulai hancur perlahan, memaksa Sheila terlempar kembali ke dunia mimpi.");
                    System.out.println("  > enter untuk melanjutkan...");
                    input.nextLine();
                    kegagalan++;
                    return;
                }
            }
        } while (true);

        System.out.println("Sheila: 'Thank you for helping me.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Firenze: 'Requiescat in pace.'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila terdiam sejenak dan terlihat kebingungan.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila: 'What does that mean?'");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Ia melangkah melewati gerbang. Cahaya perlahan menyelimuti seluruh tubuhnya, membawa Sheila menuju mimpi berikutnya.");
        System.out.println("  > enter untuk melanjutkan...");
        input.nextLine();
    }

    public static void adel() {

        Scanner input = new Scanner(System.in);

        int kesalahan = 0;
        boolean gameOver = false;

        System.out.println("***************************************************************************\r\n" + //
                        "***************************************************************************\r\n" + //
                        "***************************************************************************\r\n" + //
                        "**************************************#-***********************************\r\n" + //
                        "************************************+###:-=**************************+*****\r\n" + //
                        "***********************************#**#@#---:****+++++++*******++++++++++++\r\n" + //
                        "**********++*****+**+++++++++++*+*#*%#***#=--::++++++++++++++++++++++++++++\r\n" + //
                        "********+*++++++++++**+++++++++**%@**%#%**=-=--:.*++++++++**+*******+++++++\r\n" + //
                        "*****+***********+*+**++*+*++*++*#%+#**#*+*=---==:-++++++++++++++++++++++++\r\n" + //
                        "+++++++++++++++++++++++++*+*#*+*%#*##*#%@#@%%+-::-:=:++++++++++++++++++++++\r\n" + //
                        "+++++++++++++++++++++++++*++#%%##**##%#%#%#**=-+=*-=-:+++++++++++++++++++++\r\n" + //
                        "++++++++++++++++++++++++@%%%-#@**#%@*+%**#+*##--===--==-+++++++++++++++++++\r\n" + //
                        "+++++++++++++++++++++++##*%%*%@#+#%%**%#**%#*#%=--=:-:----+++++++++++++++++\r\n" + //
                        "+++++++++++++++++++++#*#@*#%%*#%#+*#%+*#%*#%%##==+=-::--=-=-+++++++++++++++\r\n" + //
                        "--+++++++++++++++++*%***%%#%%*+#@%#=@%%**+#**#%#===:-=--:-::::+++++++++++++\r\n" + //
                        "==--++++++++++++++**#***#%*#@++#%-+*%+*%*#+#*##*-=-=-=--:=::-=--+++++++++++\r\n" + //
                        "-==+-=++++++++++=+*%+*@@+--+%@*##=##%*%@@#%+#####%=-=---+--=--==-=-++==+===\r\n" + //
                        "#-=:=---+++++%*+***#++#+**+*+*#%%*+%-+###+##+%%#%=%--+++==-=*======-+======\r\n" + //
                        "%=-=*-+++===*%#*+**-=+%+%*%++-+##*+@@+*@#%%*#%*+%%#=#--===-=-::==--+-==+===\r\n" + //
                        "##=---:-==+#+=%+*%%+@*+**##%+=%++*%%@#*-++###*@@%#*#+-=-=--=#--+==--=--:-==\r\n" + //
                        "##===-=-%#**+*=+#*%**+###*#+#=%@*#@#+%+*%@%##*#=*%*%**====+=---==+==---==-=\r\n" + //
                        "**#:-++#%%#*-#*%+@+=##%###%#@%+%@*####+#####=%**@@@%-=-+==+#==*=:-=+=#=-=--\r\n" + //
                        "##%*-@%**#=%#*--=%#+=*##*###@*=%@%##*=@%%#+*#=%+#+#*#+=#*===+---**+--=--+=+\r\n" + //
                        "+%#%++*%#+%+%*#%*+#==+#==+*+=#+%%%#+@#*#%%%*@@%*%%*-%%==+-:==+=:+=*=++--=-=\r\n" + //
                        "##%%*@@**#%%%+=*+*#*%*=#@##%%***=#*=+**%#=#%%=#@**=@%*%#-:---=+:+=-*==+=---\r\n" + //
                        "=@#*+#%#+**+=%@=%###=*#-%-#**=**%#%@==#*#%*%@%*#+*+@#@*#@-==-+-:=:+-=-===-+\r\n" + //
                        "%##%@+=%*%*%*%*#*=#**%**%%+%#@*%%%@#@####%*=*#%@@*#@%@*##++-+-:-=+-=--:+-=+\r\n" + //
                        "===-==-+=+===%*@##=#####+#%%%%#*+=+%@+*#%%%*#%-#%%%@*@##@+---==-:==++%-=-==\r\n" + //
                        "-=-=-=--=--==-=+=-=--==-=--::------:-::-::--::-:-::::::::--::::::::--=---:-\r\n" + //
                        "-::::-::-::-:-=--::::::-:-==--------:--:::::---=--:---:::-:-------:------=-");
        // PEMBUKA DREAM WORLD
        System.out.println();

        System.out.println("Sheila berdiri di sebuah ruangan misterius.");
        System.out.println("Di hadapannya terdapat empat pintu dengan");
        System.out.println("simbol yang berbeda-beda.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Setiap pintu memiliki dunia dan tantangan");
        System.out.println("yang harus Sheila selesaikan.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila melihat sebuah pintu dengan simbol");
        System.out.println("piramida dan tulisan HISTORY.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Dengan penuh rasa penasaran, Sheila");
        System.out.println("memutuskan untuk memasuki pintu tersebut.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        // MEMASUKI DUNIA MESIR
        System.out.println();
        System.out.println(""); //tulisan

        System.out.println("Cahaya terang menyelimuti tubuh Sheila.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Ketika cahaya menghilang, ia mendapati");
        System.out.println("dirinya berada di Mesir Kuno.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Di kejauhan terlihat piramida-piramida");
        System.out.println("besar dan Sungai Nil yang mengalir.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila kemudian berjalan menuju sebuah");
        System.out.println("istana megah. Di dalamnya, ia bertemu");
        System.out.println("dengan seorang ratu bernama Cleopatra.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Cleopatra:");
        System.out.println("\"Welcome, Sheila. If you want to leave");
        System.out.println("this world, you must prove your knowledge");
        System.out.println("of history by answering my questions.\"");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        // PERTANYAAN 1
        System.out.println();
        System.out.println("========================================");
        System.out.println("              QUESTION 1");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Apa nama sungai yang memiliki peran");
        System.out.println("penting dalam perkembangan peradaban");
        System.out.println("Mesir Kuno?");
        System.out.println();
        System.out.println("A. Sungai Amazon");
        System.out.println("B. Sungai Nil");
        System.out.println("C. Sungai Gangga");
        System.out.println("D. Sungai Eufrat");

        while (true) {

            System.out.println();
            System.out.print("Jawaban kamu: ");
            String jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("B")) {

                System.out.println();
                System.out.println("Cleopatra: \"Correct!\"");
                System.out.println("Sungai Nil menjadi sumber kehidupan");
                System.out.println("bagi masyarakat Mesir Kuno.");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                System.out.println("Cahaya keemasan muncul dan kumbang");
                System.out.println("scarab yang mengawasi Sheila menghilang.");
                System.out.println("Kutukan mulai melemah.");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                break;

            } else {

                kesalahan++;

                System.out.println();
                System.out.println("Jawaban salah!");

                if (kesalahan == 1) {

                    System.out.println("Sebuah kumbang scarab ajaib muncul");
                    System.out.println("dan menyerap sebagian energi Sheila.");
                    System.out.println("Kekuatan Sheila mulai berkurang.");

                } else if (kesalahan == 2) {

                    System.out.println("Pasir ajaib mulai memenuhi ruangan.");
                    System.out.println("Langkah Sheila semakin sulit karena");
                    System.out.println("pasir mulai mengikat kakinya.");

                } else if (kesalahan == 3) {

                    System.out.println("Kutukan Firaun mencapai kekuatan penuh!");
                    gameOver = true;
                    break;
                }

                System.out.println();
                System.out.println("Sisa kesempatan kesalahan: "
                        + (3 - kesalahan));
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();
            }
        }

        if (gameOver) {
            kegagalan++;
            System.out.println("Kegagalan +1");
            badEnding(input);
            return;
        }

        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        // PERTANYAAN 2
        System.out.println();
        System.out.println("========================================");
        System.out.println("              QUESTION 2");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Siapakah nama lengkap ratu Mesir yang");
        System.out.println("terkenal dan memerintah pada masa akhir");
        System.out.println("Kerajaan Ptolemaik?");
        System.out.println();
        System.out.println("A. Cleopatra I");
        System.out.println("B. Nefertiti");
        System.out.println("C. Cleopatra VII");
        System.out.println("D. Hatshepsut");

        while (true) {

            System.out.println();
            System.out.print("Jawaban kamu: ");
            String jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("C")) {

                System.out.println();
                System.out.println("Cleopatra: \"Excellent!\"");
                System.out.println("Kamu berhasil mengenali sejarah");
                System.out.println("salah satu ratu terkenal Mesir.");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                System.out.println("Pasir ajaib yang memenuhi ruangan");
                System.out.println("perlahan berhenti bergerak.");
                System.out.println("Kutukan semakin melemah.");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                break;

            } else {

                kesalahan++;

                System.out.println();
                System.out.println("Jawaban salah!");

                if (kesalahan == 1) {

                    System.out.println("Sebuah kumbang scarab ajaib muncul");
                    System.out.println("dan menyerap sebagian energi Sheila.");

                } else if (kesalahan == 2) {

                    System.out.println("Pasir ajaib mulai memenuhi ruangan.");
                    System.out.println("Langkah Sheila semakin sulit karena");
                    System.out.println("pasir mulai mengikat kakinya.");

                } else if (kesalahan == 3) {

                    System.out.println("Kutukan Firaun mencapai kekuatan penuh!");
                    gameOver = true;
                    break;
                }

                System.out.println();
                System.out.println("Sisa kesempatan kesalahan: "
                        + (3 - kesalahan));
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();
            }
        }

        if (gameOver) {
            kegagalan++;
            System.out.println("Kegagalan +1");
            badEnding(input);
            return;
        }

        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        // PERTANYAAN 3
        System.out.println();
        System.out.println("========================================");
        System.out.println("              QUESTION 3");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Apa fungsi utama piramida yang dibangun");
        System.out.println("pada masa Mesir Kuno?");
        System.out.println();
        System.out.println("A. Tempat perdagangan");
        System.out.println("B. Tempat pemakaman raja-raja");
        System.out.println("C. Tempat tinggal rakyat");
        System.out.println("D. Tempat penyimpanan hasil panen");

        while (true) {

            System.out.println();
            System.out.print("Jawaban kamu: ");
            String jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("B")) {

                System.out.println();
                System.out.println("Cleopatra: \"Amazing! You did it!\"");
                System.out.println("Piramida dikenal sebagai makam bagi");
                System.out.println("para raja dan bangsawan penting");
                System.out.println("di Mesir Kuno.");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                System.out.println("Cahaya keemasan menyelimuti istana.");
                System.out.println("Kutukan Firaun akhirnya berhasil");
                System.out.println("dipatahkan!");
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();

                break;

            } else {

                kesalahan++;

                System.out.println();
                System.out.println("Jawaban salah!");

                if (kesalahan == 1) {

                    System.out.println("Sebuah kumbang scarab ajaib muncul");
                    System.out.println("dan menyerap sebagian energi Sheila.");

                } else if (kesalahan == 2) {

                    System.out.println("Pasir ajaib mulai memenuhi ruangan.");
                    System.out.println("Langkah Sheila semakin sulit karena");
                    System.out.println("pasir mulai mengikat kakinya.");

                } else if (kesalahan == 3) {

                    System.out.println("Kutukan Firaun mencapai kekuatan penuh!");
                    gameOver = true;
                    break;
                }

                System.out.println();
                System.out.println("Sisa kesempatan kesalahan: "
                        + (3 - kesalahan));
                System.out.println("> enter untuk melanjutkan...");
                input.nextLine();
            }
        }

        if (gameOver) {
            kegagalan++;
            System.out.println("Kegagalan +1");
            badEnding(input);
            return;
        }

        // GOOD ENDING
        goodEnding(input);
    }

    // GOOD ENDING ADEL
    public static void goodEnding(Scanner input) {

        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println();
        System.out.println("========================================");
        System.out.println("             HISTORY COMPLETED");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Setelah berhasil menjawab ketiga");
        System.out.println("pertanyaan, Sheila akhirnya berhasil");
        System.out.println("mematahkan kutukan kuno Mesir.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Cleopatra menghampiri Sheila dan");
        System.out.println("memberikan sebuah artefak kuno.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Cleopatra:");
        System.out.println("\"Congratulations, Sheila. You have");
        System.out.println("proven your knowledge of history.");
        System.out.println("The curse has finally been broken.\"");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Tiba-tiba, cahaya terang menyelimuti");
        System.out.println("seluruh ruangan.");
        System.out.println("Sebuah portal muncul di hadapan Sheila.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila membawa artefak tersebut dan");
        System.out.println("melangkah masuk ke dalam portal.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Pemandangan kerajaan Mesir perlahan");
        System.out.println("menghilang dari pandangannya.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Narrator:");
        System.out.println("\"Sheila has successfully completed");
        System.out.println("the History challenge and escaped");
        System.out.println("the ancient kingdom of Egypt.\"");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("========================================");
        System.out.println("          HISTORY COMPLETED!");
        System.out.println("========================================");
    }

    // BAD ENDING ADEL
    public static void badEnding(Scanner input) {

        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println();
        System.out.println("========================================");
        System.out.println("          THE PHARAOH'S CURSE");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Pasir di dalam istana semakin berputar.");
        System.out.println("Suasana berubah menjadi gelap dan");
        System.out.println("terdengar suara gemuruh dari dalam");
        System.out.println("bangunan istana.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Cleopatra tiba-tiba terdiam.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Cleopatra:");
        System.out.println("\"You have failed, Sheila.");
        System.out.println("The curse has claimed you.\"");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila mencoba melangkah mundur,");
        System.out.println("tetapi tubuhnya semakin kaku.");
        System.out.println("Cahaya keemasan muncul dari artefak");
        System.out.println("kuno yang berada di tangannya.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Perlahan, tubuh Sheila berubah menjadi");
        System.out.println("patung batu.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Sheila akhirnya terperangkap di dalam");
        System.out.println("istana Mesir Kuno.");
        System.out.println("Portal yang membawanya ke dunia tersebut");
        System.out.println("menghilang dan tidak ada jalan untuk");
        System.out.println("kembali.");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("Narrator:");
        System.out.println("\"Sheila failed to break the Pharaoh's");
        System.out.println("curse. Now, she is trapped forever");
        System.out.println("in the ancient kingdom of Egypt.\"");
        System.out.println("> enter untuk melanjutkan...");
        input.nextLine();

        System.out.println("========================================");
        System.out.println("                GAME OVER");
        System.out.println("          THE PHARAOH'S CURSE");
        System.out.println("========================================");
    }

    public static void Sandy() {
        tampilkanHeader();
        jalankanProlog();

        int skor = jalankanKuis();
        tampilkanHasilAkhir(skor);
    }

    // --- BAGIAN 1: PROLOG VISUAL NOVEL ---
    static void jalankanProlog() {
        narasi("Sheila yang baru saja pulang sekolah tiba-tiba dihampiri sebuah mobil putih besar dengan pintu geser tepat di depan gerbang.");
        narasi("Ketika pintu terbuka, seseorang dari dalam langsung menangkap dan membawanya masuk lalu menyekapnya.");
        narasi("Sheila dibawa ke sebuah gedung terbengkalai. Di sana, ia bertemu dengan seseorang yang dipanggil Typomaster, yang mengaku sebagai ilmuwan Neurosains.");
        narasi("Sheila diikat di sebuah kursi, dan kepalanya dipasangi alat seperti helm dengan banyak kabel yang disebut X-Helmet.");

        dialog("Typomaster", "Kamu akan kujadikan subjek penelitian atau kelinci percobaan dari X-Helmet ini.");
        narasi("Typomaster juga mengenakan X-Helmet di kepalanya.");
        dialog("Typomaster", "X-Helmet adalah alat yang memungkinkan sesama penggunanya untuk saling berkomunikasi melalui pikiran tanpa mengucapkan satu kata pun.");
        narasi("Sheila terkejut karena mendengar suara Typomaster menggema langsung di dalam kepalanya.");
        dialog("Typomaster", "Aku akan mengajukan beberapa pertanyaan, jawablah dengan benar. Jika jawabanmu di atas rata-rata, aku janji akan membebaskanmu. Tapi, jika jawaban salahmu jauh lebih banyak, bersiaplah menerima akibatnya!");
        dialog("Sheila", "Baiklah, aku paham.");
    }

    // --- BAGIAN 2: SESI KUIS & KONSEKUENSI RPG ---
    static int jalankanKuis() {
        int skor = 0;
        int tingkatBorgol = 0;

        System.out.println("\n=======================================================");
        System.out.println("  MISI: Jawab pertanyaan berikut untuk membebaskan Sheila!");
        System.out.println("=======================================================");
        tungguEnter();

        // Soal 1
        String[] opsi1 = {
            "A. 4 m/s",
            "B. 5 m/s",
            "C. 6.67 m/s",
            "D. 10 m/s"
        };
        if (ajukanPertanyaan(1,
                "Bu Tsalisah berangkat ke sekolah menggunakan sepeda motor. Ia menempuh jarak 6 kilometer dalam waktu 15 menit. Kecepatan rata-rata sepeda motor tersebut adalah...",
                opsi1, "C")) {
            skor++;
        } else {
            tingkatBorgol++;
            efekSalah(tingkatBorgol);
            if (tingkatBorgol == 3) return -1;
        }

        // Soal 2
        String[] opsi2 = {
            "A. Bertambah",
            "B. Berkurang",
            "C. Tetap sama",
            "D. Menjadi nol sepanjang gerakan"
        };
        if (ajukanPertanyaan(2,
                "Sandi bermain ayunan di taman. Ketika ayunan bergerak dari posisi paling tinggi menuju posisi paling rendah, energi potensial gravitasi ayunan akan...",
                opsi2, "B")) {
            skor++;
        } else {
            tingkatBorgol++;
            efekSalah(tingkatBorgol);
            if (tingkatBorgol == 3) return -1;
        }

        // Soal 3
        String[] opsi3 = {
            "A. Gaya gravitasi",
            "B. Gaya magnet",
            "C. Gaya listrik",
            "D. Gaya pegas"
        };
        if (ajukanPertanyaan(3,
                "Aryak mengendarai sepeda menuju rumah temannya. Ketika melewati jalan menurun, sepeda bergerak semakin cepat meskipun ia tidak mengayuh. Fenomena tersebut terutama terjadi karena...",
                opsi3, "A")) {
            skor++;
        } else {
            tingkatBorgol++;
            efekSalah(tingkatBorgol);
            if (tingkatBorgol == 3) return -1;
        }

        // Soal 4
        String[] opsi4 = {
            "A. 55 watt",
            "B. 110 watt",
            "C. 220 watt",
            "D. 440 watt"
        };
        if (ajukanPertanyaan(4,
                "Ell memasang lampu pada kamarnya. Lampu tersebut menggunakan tegangan 220 volt dan dialiri arus listrik sebesar 0,5 ampere. Daya lampu tersebut adalah...",
                opsi4, "B")) {
            skor++;
        } else {
            tingkatBorgol++;
            efekSalah(tingkatBorgol);
            if (tingkatBorgol == 3) return -1;
        }

        // Soal 5
        String[] opsi5 = {
            "A. 10 m/s",
            "B. 15 m/s",
            "C. 20 m/s",
            "D. 25 m/s"
        };
        if (ajukanPertanyaan(5,
                "Sebuah mobil balap awalnya diam. Mobil tersebut kemudian mengalami percepatan konstan sebesar 4 m/s^2 selama 5 detik. Kecepatan akhir mobil adalah...",
                opsi5, "C")) {
            skor++;
        } else {
            tingkatBorgol++;
            efekSalah(tingkatBorgol);
            if (tingkatBorgol == 3) return -1;
        }

        return skor;
    }

    // --- BAGIAN 3: EVALUASI & ENDING ---
    static void tampilkanHasilAkhir(int skor) {
        if (skor == -1) {
            dialog("Typomaster", "Sangat mengecewakan. Tekanan borgol sudah maksimal. Percobaan gagal!");
            narasi("BZZZT!! X-Helmet di kepala Sheila mengeluarkan tegangan listrik tinggi dan menyetrumnya hingga tewas.");
            System.out.println("\n*** GAME OVER: SHEILA TEWAS TERSENGAT X-HELMET ***");
            kegagalan++;
            return;
        }

        System.out.println("\n=======================================================");
        System.out.println("  HASIL AKHIR PERCOBAAN: " + skor + " / 5 Jawaban Benar");
        System.out.println("=======================================================");
        tungguEnter();

        dialog("Typomaster", "Hmm... kemampuan berpikirmu cukup mengesankan. Sesuai janjiku, kamu bebas.");
        narasi("Klik! Borgol di kursi terbuka dan X-Helmet dilepaskan dari kepala Sheila.");
        narasi("Sheila segera berlari keluar dari gedung terbengkalai itu dan selamat.");
        System.out.println("\nSheila melihat cahaya putih yang sangat terang");
    }

    // --- METHOD PENDUKUNG VISUAL NOVEL & KUIS ---
    static void tampilkanHeader() {
        System.out.println("=======================================================");
        System.out.println("           PHYSICS CHALLENGE: X-HELMET                 ");
        System.out.println("=======================================================");
        tungguEnter();
    }

    static void narasi(String teks) {
        System.out.println("\n* " + teks);
        tungguEnter();
    }

    static void dialog(String karakter, String teks) {
        System.out.println("\n[" + karakter.toUpperCase() + "]: \"" + teks + "\"");
        tungguEnter();
    }

    static void tungguEnter() {
        System.out.print("  [Tekan ENTER untuk melanjutkan...]");
        input.nextLine();
    }

    static void efekSalah(int tingkatBorgol) {
        System.out.println("\n[!] JAWABAN SALAH!");
        System.out.println("* Borgol yang mengekang Sheila semakin kencang! (Tekanan Borgol: Level " + tingkatBorgol + "/3)");
        tungguEnter();
    }

    static boolean ajukanPertanyaan(int nomor, String soal, String[] pilihan, String kunciJawaban) {
        System.out.println("\nPertanyaan " + nomor + ":");
        System.out.println(soal);
        for (String opsi : pilihan) {
            System.out.println("  " + opsi);
        }

        String jawabanUser = "";
        while (true) {
            System.out.print("\nMasukkan jawabanmu (A/B/C/D): ");
            jawabanUser = input.nextLine().trim().toUpperCase();

            if (jawabanUser.equals("A") || jawabanUser.equals("B") ||
                jawabanUser.equals("C") || jawabanUser.equals("D")) {
                break;
            } else {
                System.out.println("[!] Input tidak valid. Ketik huruf A, B, C, atau D saja.");
            }
        }

        if (jawabanUser.equals(kunciJawaban)) {
            System.out.println("\n[✓] JAWABAN BENAR! Gelombang otak Sheila stabil.");
            tungguEnter();
            return true;
        } else {
            return false;
        }
    }

    public static void tsalisah() {
        int salah = 0;
        int totalDamage = 0;
        String jawaban;
        String bonus;
        boolean menang = false;

        // ADEGAN 1: KERAJAAN
        System.out.println("@@@@@%%*%@#+***#*+++@@*#%%@%*+++*+*%%#**+#%%####%%@@@@@%**#%##*++*%%%%+++%@@@@@@@@*+*+++++##**@@@@@@\r\n" + //
                        "@%*%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%@@@@@@@@@@@@@@@@@#@@@@@@@@@@@@@@@@@@@@@@#*+@@@@@@@@@@@@@@@%@#%@\r\n" + //
                        "@*@@@@@@@@@@+*@@@@@@@@@@@@@@@@@@@@@#%%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*@\r\n" + //
                        "@+@@@@@@@@@%##%@@@@@@@@@@@@@@@@*%@**#**@#+@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*%\r\n" + //
                        "@*#@@@@@@*@@%%@@*@@@@@@@@@@@*@**=###@%#%*##@%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*%\r\n" + //
                        "%%@@@##%+@@@%%@@@+@*@@@@@@@+%+#%#*%+**+**@#*%#@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "%%@@@@@@+@@@%%@@@*@@@@@@##@*@*#@@#@#@@%@*+*+@#%#%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%%\r\n" + //
                        "@@*@@@@@@*#@%@@+%@@@@@@@**@*@*@@@#@%@@@@#*##@#@*@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%+@\r\n" + //
                        "@@#%@@@@@@@@%@@@@@@@@@@@**%*%+%%#******#****%*%*@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%%\r\n" + //
                        "@%#@@@@@@@@@%@@@@@@@@@@@@@@@#@@@%+#****##@@@*@@@@@@@@@@@@@@@@@%**#%@@+%%*#**%@@@@@@@@@@@@@@@@@@@@@%#\r\n" + //
                        "@#=#@@@@@@@@@@@@@@@@@@@@@@@**@@@@@@@%@@@@@@%##=.#-%@@@@@@@#**+@@+*+*#@@%****#*=@@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "%@@@@@@@@@@@@@@@@@@@@@@@@@@%##%@@@@@@@@@@@###%@@@@@@*@@@@%#*%@#**%%%@@@%%%*#*=%*@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "#@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%%@@@#@*@@%@@@@@@@@@@#@%%##@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "@+@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@* +@@@@%**##@@@%#***%@@@@@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "%#@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@#*@#%@@@@@@@@@@@@@@@@@@##+**@@@*+*+=*@@%*#@@@@@@@@@@@@@@@@@@@@@*@\r\n" + //
                        "@+@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*#@@#*@*+%*@@@@@@@@@@@@@@@@@*#+=*#####*+=+*%@@@@@@@@@@@@@@@@@@@@+#@\r\n" + //
                        "@+@@@@@@#+#@@@@*@@@#-%@@@@@@@@@%%@@@@##@%#%@@*%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%%\r\n" + //
                        "@+%@@@%+@@@@@@*@@@=%@**@@@@@#%@%+%@@*@@@@@%*@%@#%%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*@@@@@@@@@@@@#%\r\n" + //
                        "%*@@@%#@@*#%#+@@%==+%#-#@@*@@@@@+%@@*@#@#%*@@%+*@@*%@**#@@@@@@@@++@@@@@#@@@@@@@@@@@@%%*%@@@@@@@@@@@#\r\n" + //
                        "%%#*#+%@@###=@@#+-=@=+%%@@@@*%*#@@@@@@#**%*#@*#@@@@@*#@%%@@@*+%@@@@@@@@@@@@@@@@#@%**@@@*@*#@@@@@**#%\r\n" + //
                        "%%@*#%-=*+*@*+*=@@@%@%*@@@%#@@%*@@*#%#@@@@*%##++*@*@@@*@@@-%@@@@@@@@@@@@@@@@@@%#%*@**@%%%@#+%@@@@@%#\r\n" + //
                        "%@%=*%@@@@@@*#%@@@@@@#@@@@@@#%@@@@@%=@@@@@@*@@@@*#*+%**@:.@@@@@@@@@@@@@@@@@@@@#@*##%@@@%+@*%*@@@@@@#\r\n" + //
                        "#*#+#@@%*%@@@@=@@%**+%@@@@@@@#**@#*+@%***#%%%%%##**#*@#%@@@@@@@@@@@@@@@@@%#%@@#@*%#%@@@#+**@#@@*@@%%\r\n" + //
                        "*=@@*#@@%+*++@@+#+%#%=%@@@@@@@@%%*#@#+@@@=++=#*=@@@*@@@@%#@+*++#%@@@@@@@@#@==+*@*@#%#@#*@@#@*++@*@%%\r\n" + //
                        "*%@+@@@##@@@%%@@%#*%*##%@@@@@@@@@@@%#+#*#############@@@@@@@@@@@@@##*@#@@#@%@@#@#@##*#**%@#@#@*@#@@#\r\n" + //
                        "%=*@@@*#=%@@@@@@@%+@%+@*@@@@@@@@@@@@@@@@@@@@@@@@@@%@@@@@@@@@@@@@@@@@@%-*@@%#*+@@#+%@@%@@@@@@%++*%@%#\r\n" + //
                        "+*%@@%+@@@@@@@%*#@##=#%*@*@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%###*@@@@@@@*%**@@%#%##%##*=@@#%%@@@@*\r\n" + //
                        "@+#*%@@@@@@#*%*@@@#%#=*@*@#@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*+@#*%*@@@@@@@@**++@@@@@@@@@@#++*%@@@@*\r\n" + //
                        "#@@@@@@@++@@%+%@#*@*@%-#%+=@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@##%##%#*@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@*\r\n" + //
                        "@@@@%*%@+@@%@#+%%*###*+*+%*+@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%*%#%%@@@@@@@@@@@@@@@@@@@@@%@@@@@@@@#%@\r\n" + //
                        "@@*%@@@#%@@@@%#%@@@@@@+%%*@+*#**+%@@+*%%%%*****%***+*+@@@#+++++#%%**#%@@##%+%@@@*+**+*%*@+@@#*%%*@@@");
        System.out.println("");
        System.out.println(".--------------------------------------------------------.\r\n" + //
                        "|░█▀▀░█░█░█▀▀░▀█▀░█░░░█▀█░░░▀█▀░█░█░█▀▀░░░█░█░█▀▀░█▀▄░█▀█|\r\n" + //
                        "|░▀▀█░█▀█░█▀▀░░█░░█░░░█▀█░░░░█░░█▀█░█▀▀░░░█▀█░█▀▀░█▀▄░█░█|\r\n" + //
                        "|░▀▀▀░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀░▀░░░░▀░░▀░▀░▀▀▀░░░▀░▀░▀▀▀░▀░▀░▀▀▀|\r\n" + //
                        "'--------------------------------------------------------'");

        System.out.println("\nSheila perlahan membuka matanya.");
        System.out.println("Ia terkejut saat menyadari bahwa dirinya berada di sebuah istana megah.");
        System.out.println("Namun, suasana istana tampak kacau dan mencekam.");
        System.out.println("Seolah sebuah kejadian buruk baru saja terjadi.");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nRaja: Sheila, bantulah aku mencari putriku!");
        System.out.println("Sheila: Apa yang terjadi, Raja?");
        System.out.println("Raja: Putriku telah diculik oleh penyihir jahat.");
        System.out.println("Sheila: Baik, Raja! Aku akan menyelamatkannya!");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nRaja memberikan sebuah peta kepada Sheila.");
        System.out.println("Raja: Kamu harus melewati pasar dan hutan untuk mencapai benteng penyihir.");
        System.out.println("Sheila: Aku akan segera memulai perjalanan!");

        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        // ADEGAN 2: PASAR
        System.out.println("");
        System.out.println("░█░░░█▀▀░█░█░█▀▀░█░░░░░▀█░░░░░░░░░░█▀█░█▀█░█▀▀░█▀█░█▀▄\r\n" + //
                        "░█░░░█▀▀░▀▄▀░█▀▀░█░░░░░░█░░░░▄▄▄░░░█▀▀░█▀█░▀▀█░█▀█░█▀▄\r\n" + //
                        "░▀▀▀░▀▀▀░░▀░░▀▀▀░▀▀▀░░░▀▀▀░░░░░░░░░▀░░░▀░▀░▀▀▀░▀░▀░▀░▀");
        System.out.println("");

        System.out.println("Sheila tiba di sebuah pasar yang ramai.");
        System.out.println("Ia bertemu dengan seorang pedagang.");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nSheila: Halo, Pak! Bisakah Anda membantu saya?");
        System.out.println("Pedagang: Tentu, tetapi jawablah pertanyaanku dahulu!");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nSOAL 1 - OPERASI HITUNG CAMPURAN");
        System.out.println("Pedagang memiliki 120 buah apel.");
        System.out.println("Ia menjual 35 apel, kemudian membeli 4 keranjang.");
        System.out.println("Setiap keranjang berisi 15 apel.");
        System.out.println("Berapa jumlah apel pedagang sekarang?");

        System.out.println("\nA. 135 apel");
        System.out.println("B. 145 apel");
        System.out.println("C. 155 apel");
        System.out.println("D. 165 apel");

        salah = 0;

        do {
            System.out.print("\nMasukkan jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("B")) {
                System.out.println("\nPedagang: Luar biasa! Jawabanmu benar!");

                if (salah == 0) {
                    totalDamage += 30;
                    System.out.println("Kamu mendapatkan RAMUAN KUAT!");
                } else if (salah == 1) {
                    totalDamage += 20;
                    System.out.println("Kamu mendapatkan RAMUAN SEDANG!");
                } else {
                    totalDamage += 10;
                    System.out.println("Kamu mendapatkan RAMUAN LEMAH!");
                }

            } else {
                salah++;
                System.out.println("\nPedagang: Jawabanmu belum tepat!");

                if (salah < 3) {
                    System.out.println("Coba lagi!");
                    System.out.println("Kesempatan tersisa: " + (3 - salah));
                } else {
                    System.out.println("Kamu sudah salah 3 kali!");
                    System.out.println("Ramuan gagal didapatkan.");
                }
            }

        } while (!jawaban.equals("B") && salah < 3);

        System.out.println("\nTotal kekuatan ramuan: " + totalDamage);
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nPedagang: Ikuti jalan di sebelah utara pasar.");
        System.out.println("Di sana terdapat sebuah hutan.");
        System.out.println("Sheila: Terima kasih, Pak!");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        // ADEGAN 3: HUTAN
        System.out.println("");
        System.out.println("░█░░░█▀▀░█░█░█▀▀░█░░░░░▀▀▄░░░░░░░░░█░█░█░█░▀█▀░█▀█░█▀█\r\n" + //
                        "░█░░░█▀▀░▀▄▀░█▀▀░█░░░░░▄▀░░░░▄▄▄░░░█▀█░█░█░░█░░█▀█░█░█\r\n" + //
                        "░▀▀▀░▀▀▀░░▀░░▀▀▀░▀▀▀░░░▀▀▀░░░░░░░░░▀░▀░▀▀▀░░▀░░▀░▀░▀░▀");
        System.out.println("");

        System.out.println("Sheila memasuki hutan yang lebat.");
        System.out.println("Tiba-tiba, seorang penjaga hutan menghadangnya.");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nPenjaga Hutan: Berhenti! Siapa kamu?");
        System.out.println("Sheila: Aku ingin menyelamatkan putri Raja!");
        System.out.println("Penjaga Hutan: Jika ingin melewati hutan ini, jawablah tantanganku!");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nSOAL 2 - OPERASI PECAHAN");
        System.out.println("Penjaga hutan memiliki 240 kg persediaan makanan.");
        System.out.println("Sebanyak 2/5 digunakan untuk memberi makan hewan.");
        System.out.println("Kemudian, 1/4 dari sisanya digunakan kembali.");
        System.out.println("Berapa kg makanan yang masih tersisa?");

        System.out.println("\nA. 96 kg");
        System.out.println("B. 108 kg");
        System.out.println("C. 120 kg");
        System.out.println("D. 144 kg");

        salah = 0;

        do {
            System.out.print("\nMasukkan jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("B")) {
                System.out.println("\nPenjaga Hutan: Luar biasa! Jawabanmu benar!");

                if (salah == 0) {
                    totalDamage += 30;
                    System.out.println("Kamu mendapatkan RAMUAN KUAT!");
                } else if (salah == 1) {
                    totalDamage += 20;
                    System.out.println("Kamu mendapatkan RAMUAN SEDANG!");
                } else {
                    totalDamage += 10;
                    System.out.println("Kamu mendapatkan RAMUAN LEMAH!");
                }

            } else {
                salah++;
                System.out.println("\nPenjaga Hutan: Jawabanmu belum tepat!");

                if (salah < 3) {
                    System.out.println("Coba lagi!");
                    System.out.println("Kesempatan tersisa: " + (3 - salah));
                } else {
                    System.out.println("Kamu sudah salah 3 kali!");
                    System.out.println("Ramuan gagal didapatkan.");
                }
            }

        } while (!jawaban.equals("B") && salah < 3);

        System.out.println("\nTotal kekuatan ramuan: " + totalDamage);
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nPenjaga Hutan: Ikuti jalan di balik pepohonan besar.");
        System.out.println("Di sanalah benteng penyihir berada.");
        System.out.println("Sheila: Terima kasih! Aku akan melanjutkan perjalanan.");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        // ADEGAN 4: BENTENG PENYIHIR
        System.out.println("");
        System.out.println("░█░░░█▀▀░█░█░█▀▀░█░░░░░▀▀█░░░░░░░░░█▀▄░█▀▀░█▀█░▀█▀░█▀▀░█▀█░█▀▀\r\n" + //
                        "░█░░░█▀▀░▀▄▀░█▀▀░█░░░░░░▀▄░░░▄▄▄░░░█▀▄░█▀▀░█░█░░█░░█▀▀░█░█░█░█\r\n" + //
                        "░▀▀▀░▀▀▀░░▀░░▀▀▀░▀▀▀░░░▀▀░░░░░░░░░░▀▀░░▀▀▀░▀░▀░░▀░░▀▀▀░▀░▀░▀▀▀");
        System.out.println("");

        System.out.println("Sheila akhirnya tiba di benteng penyihir.");
        System.out.println("Ia melihat sang putri dikurung di dalam penjara.");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nPenyihir: Berani sekali kamu datang ke tempatku!");
        System.out.println("Sheila: Aku datang untuk menyelamatkan sang putri!");
        System.out.println("Penyihir: Jika ingin menyelamatkannya, jawablah tantangan terakhir dariku!");
        System.out.println("Sheila: Aku tidak takut! Berikan tantanganmu!");
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        System.out.println("\nSOAL 3 - OPERASI PERSENTASE");
        System.out.println("Penyihir memiliki 500 kristal ajaib.");
        System.out.println("Sebanyak 20% digunakan untuk membuat ramuan.");
        System.out.println("Sheila mengambil 35% dari sisa kristal.");
        System.out.println("Berapa banyak kristal yang berhasil diambil Sheila?");

        System.out.println("\nA. 120 kristal");
        System.out.println("B. 130 kristal");
        System.out.println("C. 140 kristal");
        System.out.println("D. 150 kristal");

        salah = 0;

        do {
            System.out.print("\nMasukkan jawaban (A/B/C/D): ");
            jawaban = input.nextLine();

            if (jawaban.equals("C")) {
                System.out.println("\nPenyihir: Tidak mungkin! Jawabanmu benar!");

                if (salah == 0) {
                    totalDamage += 30;
                    System.out.println("Kamu mendapatkan RAMUAN KUAT!");
                } else if (salah == 1) {
                    totalDamage += 20;
                    System.out.println("Kamu mendapatkan RAMUAN SEDANG!");
                } else {
                    totalDamage += 10;
                    System.out.println("Kamu mendapatkan RAMUAN LEMAH!");
                }

            } else {
                salah++;
                System.out.println("\nPenyihir: Jawabanmu belum tepat!");

                if (salah < 3) {
                    System.out.println("Coba lagi!");
                    System.out.println("Kesempatan tersisa: " + (3 - salah));
                } else {
                    System.out.println("Kamu sudah salah 3 kali!");
                    System.out.println("Ramuan gagal didapatkan.");
                }
            }

        } while (!jawaban.equals("C") && salah < 3);

        System.out.println("\nTotal kekuatan ramuan: " + totalDamage);

        System.out.println("\nTekan ENTER untuk melanjutkan...");
        input.nextLine();

        // ADEGAN 5: PERTARUNGAN AKHIR
        System.out.println("");
        System.out.println("░█▀█░█▀▀░█▀▄░▀█▀░█▀█░█▀▄░█░█░█▀█░█▀▀░█▀█░█▀█░░░▀█▀░█▀▀░█▀▄░█▀█░█░█░█░█░▀█▀░█▀▄\r\n" + //
                        "░█▀▀░█▀▀░█▀▄░░█░░█▀█░█▀▄░█░█░█░█░█░█░█▀█░█░█░░░░█░░█▀▀░█▀▄░█▀█░█▀▄░█▀█░░█░░█▀▄\r\n" + //
                        "░▀░░░▀▀▀░▀░▀░░▀░░▀░▀░▀░▀░▀▀▀░▀░▀░▀▀▀░▀░▀░▀░▀░░░░▀░░▀▀▀░▀░▀░▀░▀░▀░▀░▀░▀░▀▀▀░▀░▀");
        System.out.println("");

        System.out.println("\nTotal damage yang terkumpul: " + totalDamage);
        System.out.println("HP Penyihir: 80");

        System.out.println("\nPenyihir mulai menyerang Sheila!");

        if (totalDamage >= 80) {

            System.out.println("\nKristal Sheila mengeluarkan cahaya yang sangat terang!");
            System.out.println("Sheila berhasil menahan serangan penyihir.");
            System.out.println("Penyihir: Tidak mungkin! Dari mana kau mendapatkan kekuatan sebesar ini?");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("Sheila mengarahkan kristalnya dan melancarkan serangan terakhir.");
            System.out.println("DUARRR! Penyihir berhasil dikalahkan!");

            menang = true;

        } else if (totalDamage >= 50) {

            System.out.println("\nSerangan penyihir mengenai Sheila!");
            System.out.println("Sheila terpental dan mengalami luka.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("Sheila: Agh... serangannya sangat kuat!");
            System.out.println("Namun, Sheila tidak menyerah.");
            System.out.println("Ia mencoba bangkit dan mengumpulkan sisa kekuatan kristalnya.");
            System.out.println("\nSheila: Aku tidak boleh menyerah sekarang!");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("Kristal kembali bersinar meskipun cahayanya mulai melemah.");
            System.out.println("Sheila melancarkan serangan balasan kepada penyihir.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("\nPenyihir: Tidak! Bagaimana mungkin kau masih bisa melawan?");
            System.out.println("Dengan sisa kekuatannya, Sheila berhasil mengalahkan penyihir!");

            menang = true;

        } else {

            System.out.println("\nKristal Sheila hanya mengeluarkan cahaya yang sangat redup.");
            System.out.println("Serangan penyihir membuat Sheila terpental jauh.");
            System.out.println("Sheila kesulitan untuk bangkit.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();

            System.out.println("\nSheila: Aku tidak boleh menyerah...");
            System.out.println("Tiba-tiba, kristal mengeluarkan cahaya kecil.");
            System.out.println("Sebuah pertanyaan muncul sebagai kesempatan terakhir Sheila.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();

            System.out.println("");
            System.out.println("░█░█░█▀▀░█▀▀░█▀▀░█▄█░█▀█░█▀█░▀█▀░█▀█░█▀█░░░▀█▀░█▀▀░█▀▄░█▀█░█░█░█░█░▀█▀░█▀▄░█▄█░█░█\r\n" + //
                                "░█▀▄░█▀▀░▀▀█░█▀▀░█░█░█▀▀░█▀█░░█░░█▀█░█░█░░░░█░░█▀▀░█▀▄░█▀█░█▀▄░█▀█░░█░░█▀▄░█░█░█░█\r\n" + //
                                "░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀░▀░▀░░░▀░▀░░▀░░▀░▀░▀░▀░░░░▀░░▀▀▀░▀░▀░▀░▀░▀░▀░▀░▀░▀▀▀░▀░▀░▀░▀░▀▀▀");
            System.out.println("");

            System.out.println("Berapakah hasil dari 15 x 4?");

            System.out.println("\nA. 45");
            System.out.println("B. 50");
            System.out.println("C. 60");
            System.out.println("D. 65");

            System.out.print("\nMasukkan jawaban (A/B/C/D): ");
            bonus = input.nextLine();

            if (bonus.equals("C")) {

                System.out.println("\nJawaban benar!");
                System.out.println("Kristal kembali bersinar dengan sangat terang.");
                System.out.println("Sheila bangkit dan mengerahkan seluruh kekuatannya.");
                System.out.println("\nTekan ENTER untuk melanjutkan...");
                input.nextLine();

                System.out.println("Serangan terakhir Sheila berhasil mengalahkan penyihir!");

                menang = true;

            } else {

                System.out.println("\nJawaban salah!");
                System.out.println("Kristal kehilangan seluruh cahayanya.");
                System.out.println("\nTekan ENTER untuk melanjutkan...");
                input.nextLine();
                System.out.println("Sheila tidak memiliki kekuatan untuk melawan penyihir.");

                menang = false;
            }
        }

        // ADEGAN 6: ENDING
        if (menang) {
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("");
            System.out.println("░█▀▀░█▀█░█▀▄░▀█▀░█▀█░█▀▀\r\n" + //
                                "░█▀▀░█░█░█░█░░█░░█░█░█░█\r\n" + //
                                "░▀▀▀░▀░▀░▀▀░░▀▀▀░▀░▀░▀▀▀");
            System.out.println("");

            System.out.println("\nSheila segera membuka pintu penjara.");
            System.out.println("Putri: Sheila! Terima kasih telah menyelamatkanku!");
            System.out.println("Sheila: Ayo, kita kembali ke kerajaan!");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();

            System.out.println("\nSheila dan sang putri akhirnya kembali ke kerajaan.");
            System.out.println("\nRaja: Putriku! Akhirnya kamu kembali!");
            System.out.println("Raja: Terima kasih banyak, Sheila! Kamu telah menyelamatkan kerajaan kami!");
            System.out.println("Putri: Sheila adalah pahlawan kerajaan!");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();

            System.out.println("Kepala sheila tiba-tiba terasa sangat pusing...");
            System.out.println("Pandangan Sheila mulai berputar dan dipenuhi cahaya kunang-kunang.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();

            System.out.println("\nSheila: Apa yang terjadi padaku...?");
            System.out.println("Sheila: Kenapa semuanya terlihat berputar...?");

            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("\nPerlahan, Sheila kehilangan kesadarannya...");
            System.out.println("Cahaya terang menyelimuti seluruh tubuhnya.");

        } else {
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("");
            System.out.println("░█▀▀░█▀█░█▄█░█▀▀░░░█▀█░█░█░█▀▀░█▀▄\r\n" + //
                                "░█░█░█▀█░█░█░█▀▀░░░█░█░▀▄▀░█▀▀░█▀▄\r\n" + //
                                "░▀▀▀░▀░▀░▀░▀░▀▀▀░░░▀▀▀░░▀░░▀▀▀░▀░▀");
            System.out.println("");

            System.out.println("\nSheila gagal mengalahkan penyihir.");
            System.out.println("Putri masih terkurung di dalam benteng.");
            System.out.println("\nTekan ENTER untuk melanjutkan...");
            input.nextLine();
            System.out.println("\nPerlahan, Sheila kehilangan kesadarannya...");
            System.out.println("Cahaya terang menyelimuti seluruh tubuhnya.");
            kegagalan++;
        }
    }
}