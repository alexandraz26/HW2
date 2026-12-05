package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] mCollectibles = new Collectible[];
	private int mCurrentCount = 0;

	public NaiveInventory() {
		this.mCollectibles = new Collectible[INITIAL_CAPACITY];
		this.mCurrentCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (this.mCurrentCount == this.mCollectibles.length){
			Collectible[] resized = new Collectible[this.mCollectibles.length * 2];
			for (int i = 0; i<this.mCurrentCount; i++){
				resized[i] = this.mCollectibles[i];
			}
			this.mCollectibles = resized;
		}
		this.mCollectibles[this.mCurrentCount] = collectible;
		this.mCurrentCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < this.mCurrentCount; i++) {
			totalWeight += (float) this.mCollectibles[i].getWeight();
		}
		return totalWeight;
	}


	@Override
	public int getCurrentCount() {
		return this.mCurrentCount;;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.mCollectibles;
	}
}
