package edu.uci.ics.jung.visualization.spatial.rtree;

import java.awt.geom.Rectangle2D;
import java.util.Comparator;
import java.util.Map;

/**
 * A comparator to compare along the x-axis, Map.Entries where the values are Rectangle2D First
 * compare the min x values, then the max x values
 *
 * @author Tom Nelson
 * @param <T>
 */
public class HorizontalEdgeMapEntryComparator<T> implements Comparator<Map.Entry<T, Rectangle2D>> {
  /**
   * Compares its two arguments for order. Returns a negative integer, zero, or a positive integer
   * as the first argument is less than, equal to, or greater than the second.
   *
   * <p>
   *
   * <p>In the foregoing description, the notation <code>sgn(</code><i>expression</i><code>)</code>
   * designates the mathematical <i>signum</i> function, which is defined to return one of <code>-1
   * </code>, <code>0</code>, or <code>1</code> according to whether the value of <i>expression</i>
   * is negative, zero or positive.
   *
   * <p>
   *
   * <p>The implementor must ensure that <code>sgn(compare(x, y)) == -sgn(compare(y, x))</code> for
   * all <code>x</code> and <code>y</code>. (This implies that <code>compare(x, y)</code> must throw
   * an exception if and only if <code>compare(y, x)</code> throws an exception.)
   *
   * <p>
   *
   * <p>The implementor must also ensure that the relation is transitive: <code>
   * ((compare(x, y)&gt;0)
   * &amp;&amp; (compare(y, z)&gt;0))</code> implies <code>compare(x, z)&gt;0</code>.
   *
   * <p>
   *
   * <p>Finally, the implementor must ensure that <code>compare(x, y)==0</code> implies that <code>
   * sgn(compare(x, z))==sgn(compare(y, z))</code> for all <code>z</code>.
   *
   * <p>
   *
   * <p>It is generally the case, but <i>not</i> strictly required that <code>(compare(x, y)==0) ==
   * (x.equals(y))</code>. Generally speaking, any comparator that violates this condition should
   * clearly indicate this fact. The recommended language is "Note: this comparator imposes
   * orderings that are inconsistent with equals."
   *
   * @param left the first object to be compared.
   * @param right the second object to be compared.
   * @return a negative integer, zero, or a positive integer as the first argument is less than,
   *     equal to, or greater than the second.
   * @throws NullPointerException if an argument is null and this comparator does not permit null
   *     arguments
   * @throws ClassCastException if the arguments' types prevent them from being compared by this
   *     comparator.
   */
  public int compare(Rectangle2D left, Rectangle2D right) {
    if (left.getMinX() == right.getMinX()) {
      if (left.getMaxX() == right.getMaxX()) return 0;
      if (left.getMaxX() < right.getMaxX()) return -1;
      else return 1;
    } else {
      if (left.getMinX() < right.getMinX()) return -1;
      return 1;
    }
  }

  @Override
  public int compare(Map.Entry<T, Rectangle2D> leftNode, Map.Entry<T, Rectangle2D> rightNode) {
    return compare(leftNode.getValue(), rightNode.getValue());
  }

  public int compare(Node<?> leftNode, Node<?> rightNode) {
    return compare(leftNode.getBounds(), rightNode.getBounds());
  }
}
