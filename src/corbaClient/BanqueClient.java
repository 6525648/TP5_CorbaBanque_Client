package corbaClient;

import org.omg.CORBA.ORB;
import org.omg.CORBA.Object;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import corbaBanque.Compte;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;


public class BanqueClient {
    public static <tabComptes> void main(String[] args) {
        try {
            System.out.println("👤 Démarrage Client CORBA Banque...");

            ORB orb = ORB.init(args, null);

            Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            String name = "BanqueService";
            IBanqueRemote banqueRemote = IBanqueRemoteHelper.narrow(ncRef.resolve_str(name));

            System.out.println("✅ Connexion au serveur établie!");

            // === TESTS ===
            System.out.println("\n1. 🆕 CRÉATION DE COMPTES");
            Compte compte1 = new Compte();
            compte1.code = 1001;  // CHANGÉ : int directement
            compte1.solde = 5000.0f;

            Compte compte2 = new Compte();
            compte2.code = 1002;  // CHANGÉ : int directement
            compte2.solde = 3000.0f;

            banqueRemote.creerCompte(compte1);
            banqueRemote.creerCompte(compte2);

            System.out.println("\n2. 💰 VERSEMENT");
            banqueRemote.verser(1001, 1500.0f);  // CHANGÉ : int directement

            System.out.println("\n3. 💳 RETRAIT");
            banqueRemote.retirer(1002, 500.0f);  // CHANGÉ : int directement

            System.out.println("\n4. 🔍 CONSULTATION COMPTE");
            Compte compteConsult = banqueRemote.getCompte(1001);  // CHANGÉ : int directement
            System.out.println("📋 Compte " + compteConsult.code + " - Solde: " + compteConsult.solde + " €");

            System.out.println("\n5. 📊 LISTE TOUS LES COMPTES");
            Compte[] tousComptes = banqueRemote.getComptes();
            System.out.println("--- LISTE DES COMPTES ---");
            for (int i = 0; i < tousComptes.length; i++) {
                Compte c;
                c = tousComptes[i];
                System.out.println("🏦 Compte " + c.code + " - Solde: " + c.solde + " €");
            }

            System.out.println("\n6. 🔄 CONVERSION EURO → DINAR");
            double montantConverti = banqueRemote.conversion(100.0f);
            System.out.println("💱 100.0 € = " + montantConverti + " DT");

            System.out.println("\n🎉 TOUTES LES OPÉRATIONS RÉUSSIES !");

        } catch (Exception e) {
            System.err.println("❌ ERREUR Client: " + e);
            e.printStackTrace();
        }
    }
}
