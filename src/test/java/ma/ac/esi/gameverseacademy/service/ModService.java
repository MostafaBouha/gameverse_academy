// ================================================================
// PACKAGE : ma.ac.esi.gameverseacademy.service
// FICHIER  : ModService.java (COMPLET)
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
            System.out.println("Titre invalide dans ModService");
            return false;
        }
        
        boolean result = modRepository.insertMod(mod);
        System.out.println("Résultat insertMod dans ModService: " + result);
        return result;
    }

    // ============ NOUVELLES MÉTHODES POUR UPDATE/DELETE ============
    
    /**
     * Met à jour un mod existant
     * @param mod Le mod avec les nouvelles valeurs
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateMod(Mod mod) {
        // Validation
        if (mod == null || mod.getId() <= 0) {
            System.out.println("Mod invalide ou ID manquant dans ModService");
            return false;
        }
        
        if (mod.getTitle() == null || mod.getTitle().trim().isEmpty()) {
            System.out.println("Titre invalide pour la mise à jour");
            return false;
        }
        
        // Appel au repository (à ajouter dans ModRepository)
        boolean result = modRepository.updateMod(mod);
        System.out.println("Résultat updateMod dans ModService: " + result);
        return result;
    }
    
    /**
     * Supprime un mod par son ID
     * @param id L'identifiant du mod à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteMod(int id) {
        if (id <= 0) {
            System.out.println("ID invalide pour la suppression");
            return false;
        }
        
        // Appel au repository (à ajouter dans ModRepository)
        boolean result = modRepository.deleteMod(id);
        System.out.println("Résultat deleteMod dans ModService: " + result);
        return result;
    }
    
    /**
     * Vérifie si un mod existe
     * @param id L'identifiant du mod
     * @return true si le mod existe, false sinon
     */
    public boolean modExists(int id) {
        return getModById(id) != null;
    }
}