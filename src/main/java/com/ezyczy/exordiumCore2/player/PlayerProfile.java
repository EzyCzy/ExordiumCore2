package com.ezyczy.exordiumCore2.player;

import com.ezyczy.exordiumCore2.exceptions.InvalidTypeException;

import java.util.UUID;

public class PlayerProfile {

	UUID playerId;
	int valorLevel;
	long valorExp;
	int industryLevel;
	long industryExp;
	int flourishLevel;
	long flourishExp;
	public final int MAX_EXP_LEVEL = 60;

	PlayerProfile (UUID playerId) {
		this.playerId = playerId;
	}

	public UUID getPlayerId() {
		return playerId;
	}

	public int getValorLevel() {
		return valorLevel;
	}

	public long getValorExp() {
		return valorExp;
	}

	public int getIndustryLevel() {
		return industryLevel;
	}

	public long getIndustryExp() {
		return industryExp;
	}

	public int getFlourishLevel() {
		return flourishLevel;
	}

	public long getFlourishExp() {
		return flourishExp;
	}

	public void handleExperienceGain(ExperienceType expType, long expGain) throws InvalidTypeException, IllegalArgumentException {
		if (expGain < 0) {
			throw new IllegalArgumentException("expGain is negative: " + expGain);
		}
		int levelGain = 0;
		long currentExp = expGain;
		int currentLevel = 0;
		switch(expType) {
			case VALOR:
				currentLevel = valorLevel;
				currentExp += valorExp;
				break;
			case INDUSTRY:
				currentLevel = industryLevel;
				currentExp += industryExp;
				break;
			case FLOURISH:
				currentLevel = flourishLevel;
				currentExp += flourishExp;
				break;
			default:
				throw new InvalidTypeException("Invalid experience type");
		}

		while (currentExp >= getMaxExp(currentLevel) && currentLevel < MAX_EXP_LEVEL) {
			currentExp -= getMaxExp(currentLevel);
			currentLevel++;
		}

		switch(expType) {
			case VALOR:
				valorLevel = currentLevel;
				valorExp = currentExp;
				break;
			case INDUSTRY:
				industryLevel = currentLevel;
				industryExp = currentExp;
				break;
			case FLOURISH:
				flourishLevel = currentLevel;
				flourishExp = currentExp;
				break;
			default:
				throw new InvalidTypeException("Invalid experience type");
		}
	}

	public long getMaxExp(int level) {
		return Math.round((350*level) + (1500*Math.log(level+4)) - 1000);
	}
}
