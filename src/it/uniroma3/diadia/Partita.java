package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */

public class Partita {
	private Labirinto labirinto;
	private Giocatore giocatore;
	private Stanza stanzaCorrente;
	private boolean finita;
	
	public Partita() {
		this.labirinto = new Labirinto();
		this.giocatore = new Giocatore();
		this.stanzaCorrente = labirinto.getStanzaIniziale();
		this.finita = false;
	}
	
	public Stanza getStanzaCorrente() {
		return stanzaCorrente;
	}
	public void setStanzaCorrente(Stanza stanzaCorrente) {
		this.stanzaCorrente = stanzaCorrente;
	}
	
	public Labirinto getLabirinto() {
		return labirinto;
	}
	public Giocatore getGiocatore() {
		return giocatore;
	}
	
	public boolean vinta() {
		return stanzaCorrente == labirinto.getStanzaVincente();
	}
	
	public boolean isFinita() {
		return finita || vinta() || (giocatore.getCfu() == 0);
	}
	
	public void setFinita() {
		this.finita = true;
	}
}

