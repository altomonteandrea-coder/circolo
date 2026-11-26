package it.unirc.pwm.circolo.dao;

import it.unirc.pwm.circolo.model.Serie;

public interface SerieDAO {
	public boolean salvaSerie(Serie s);

	public Serie getSerie(int id);

	public boolean eliminaSerie(int id);
}