import java.util.Scanner;

public class arenapertarungan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        musuh[] gelombangMonster = new musuh[4];
        gelombangMonster[0] = new slime();
        gelombangMonster[1] = new naga();
        gelombangMonster[2] = new slime();
        gelombangMonster[3] = new zombie();

        System.out.println("==============================");
        System.out.println(" SELAMAT DATANG DI ARENA PERTEMPURAN RPG ");
        System.out.println("==============================\n");
        System.out.println("AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermain = true;

        while (isBermain) {
            System.out.println("\n--- STATUS MONSTER ---");
            for (int i = 0; i < gelombangMonster.length; i++) {
                System.out.println((i + 1) + ". "
                        + gelombangMonster[i].namaMusuh + " (HP: "
                        + gelombangMonster[i].healthPoint + ")");
            }

            System.out.println("5. Kabur dari pertarungan");
            System.out.println("\nPilih target monster yang ingin diserang (1/2/3/4) atau 5 untuk kabur:");
            int pilihanTarget = input.nextInt();

            if (pilihanTarget == 5) {
                System.out.println("Anda lari karena ketakutan dari aura Heavenly Dao monster...");
                isBermain = false;
                continue;
            }

            if (pilihanTarget < 1 || pilihanTarget > 4) {
                System.out.println("Pilihan tidak valid! Anda membuang giliran.");
            } else {
                System.out.println("Masukkan kekuatan serangan Anda (10 - 1000): ");
                int power = input.nextInt();
                System.out.println("\n>>> HASIL SERANGAN ANDA <<<");
                int indeksMonster = pilihanTarget - 1;
                gelombangMonster[indeksMonster].terimaDamage(power);

                if (gelombangMonster[indeksMonster].healthPoint <= 0) {
                    System.out.println(gelombangMonster[indeksMonster].namaMusuh + "berhasil dikalahkan!");
                    if (gelombangMonster[indeksMonster] instanceof bisaloot) {
                        bisaloot monsterLoot = (bisaloot) gelombangMonster[indeksMonster];
                        monsterLoot.jatuhkanItem();
                    }
                }
            }

            System.out.println("\n--- GILIRAN MONSTER MEMBALAS HEAVENLY DAO ---");
    
            for (int i = 0; i < gelombangMonster.length; i++) {
                if (gelombangMonster[i].healthPoint > 0) {
                    musuh monsterAktif = gelombangMonster[i];
                    monsterAktif.suaraKhas();

                    if (monsterAktif instanceof bisaterbang) {
                        System.out.println("PERINGATAN! SERANGAN UDARA TERDETEKSI!");
                        bisaterbang monsterTerbang = (bisaterbang) monsterAktif;
                        monsterTerbang.lepasLandas();
                        monsterTerbang.seranganUdara(); 

                    } else {
                        monsterAktif.serangPemain();
                    }
                }
            }
            System.out.println("--------------------------------------------------");
        }

        boolean semuaMati = true;
        for (int i = 0; i < gelombangMonster.length; i++)
        if (gelombangMonster[i].healthPoint > 0) {
            semuaMati = false;
            break;
        }

        if (semuaMati) {
            System.out.println("\nSELAMAT ANDA TELAH MEMBUNUH GELOMBANG MONSTER!");
            isBermain = false;
        }

        input.close();
        System.out.println("Permainan Berakhir.");
    }
}
