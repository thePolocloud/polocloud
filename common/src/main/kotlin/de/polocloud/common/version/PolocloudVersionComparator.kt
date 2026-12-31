package de.polocloud.common.version

/**
 * Compares two [PolocloudVersion] instances using full semantic ordering:
 *
 * 1. Major version
 * 2. Minor version
 * 3. Patch version
 * 4. Channel stability ([PolocloudReleaseChannel.priority] — higher = more stable)
 * 5. Numeric builds by value, followed by textual build identifiers in lexicographic order
 */
internal object PolocloudVersionComparator {

    fun compare(a: PolocloudVersion, b: PolocloudVersion): Int {
        a.major.compareTo(b.major).takeIf { it != 0 }?.let { return it }
        a.minor.compareTo(b.minor).takeIf { it != 0 }?.let { return it }
        a.patch.compareTo(b.patch).takeIf { it != 0 }?.let { return it }
        a.channel.priority.compareTo(b.channel.priority).takeIf { it != 0 }?.let { return it }

        val aBuild = a.build.toBigIntegerOrNull()
        val bBuild = b.build.toBigIntegerOrNull()

        return when {
            aBuild != null && bBuild != null -> aBuild.compareTo(bBuild)
            aBuild != null -> -1
            bBuild != null -> 1
            else -> a.build.compareTo(b.build)
        }
    }
}