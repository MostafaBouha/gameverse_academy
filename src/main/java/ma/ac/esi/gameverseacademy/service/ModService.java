// ================================================================
// PACKAGE : ma.ac.esi.gameverseacademy.service
// FICHIER  : ModService.java
// ================================================================
package ma.ac.esi.gameverseacademy.service;

import ma.ac.esi.gameverseacademy.model.Mod;
import ma.ac.esi.gameverseacademy.repository.ModRepository;

import java.util.List;

public class ModService {

    private ModRepository modRepository = new ModRepository();

    // ── Retourne tous les mods ───────────────────────────────────
    public List<Mod> getAllMods() {
        return modRepository.getAllMods();
    }

    // ── Retourne un mod par son ID ───────────────────────────────
    public Mod getModById(int id) {
        return modRepository.getModById(id);
    }

    // ── Retourne les mods filtrés par catégorie ──────────────────
    public List<Mod> getModsByCategory(String category) {
        List<Mod> all      = modRepository.getAllMods();
        List<Mod> filtered = new java.util.ArrayList<>();
        for (Mod mod : all) {
            if (mod.getCategory() != null &&
                mod.getCategory().equalsIgnoreCase(category)) {
                filtered.add(mod);
            }
        }
        return filtered;
    }
 
    public boolean submitMod(Mod mod) {
        // Validation minimale : le titre est obligatoire
        if (mod.getTitle() == null || mod.getTitle().trim().isEmpty()) {
            System.out.println("Titre invalide dans ModService"); // Debug
            return false;
        }
        
        boolean result = modRepository.insertMod(mod);
        System.out.println("Résultat insertMod dans ModService: " + result); // Debug
        return result;
    }

}