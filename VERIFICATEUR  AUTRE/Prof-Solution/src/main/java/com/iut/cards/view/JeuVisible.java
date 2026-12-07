package com.iut.cards.view;

import com.iut.cards.controller.GameController;

public interface JeuVisible {
    void demandeNomJoueur();
    void demandeRetournerCarte();
    void demandeNouveauJeu();
    void montreNomJoueur(int index, String nom);
    void montreFaceCacheJoueur(int index, String nom);
    void montreCarteJoueur(int index, String nom, String rang, String couleur);
    void montreGagnant(String nom);
    void setController(GameController gc);
}
