package dev.leadlight.dh;

/**
 * Which generation of Distant Horizons is installed, told by the one class that exists in 3.4 and
 * not before.
 * <p>
 * DH 3.4 published its terrain renderer as API, moved the pass behind its render definition and
 * widened its vertex from sixteen bytes to twenty-four, adding the sub-block offset. The vertex
 * layout is needed when a pack's far terrain programs are translated, which is before
 * {@link DhLods} resolves anything, so the answer is asked of the class path and kept here, by
 * name, as every reach into DH in this engine is.
 */
public final class DhGeneration {

	/** The published terrain renderer, which 3.3 does not have. */
	static final String TERRAIN_RENDERER_API = "com.seibel.distanthorizons.api.interfaces."
			+ "render.renderDef.IDhApiTerrainRenderer";

	private static volatile Boolean modern;

	private DhGeneration() {
	}

	/**
	 * Whether the installed DH is 3.4 or later. False for 3.3 and for no DH at all, the layout of
	 * the second being of no consequence since nothing is drawn from it.
	 */
	public static boolean modern() {
		Boolean known = modern;
		if (known == null) {
			known = present(TERRAIN_RENDERER_API);
			modern = known;
		}

		return known;
	}

	private static boolean present(String name) {
		try {
			Class.forName(name, false, DhGeneration.class.getClassLoader());
			return true;
		} catch (ClassNotFoundException | LinkageError e) {
			return false;
		}
	}
}
