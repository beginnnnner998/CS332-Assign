package funsets

import common._

object FunSets {

  type Set = Int => Boolean

  def contains(s: Set, elem: Int): Boolean = s(elem)

  // 单元素集合
  def singletonSet(elem: Int): Set = x => x == elem

  // 并集
  def union(s: Set, t: Set): Set = x => s(x) || t(x)

  // 交集
  def intersect(s: Set, t: Set): Set = x => s(x) && t(x)

  // 差集
  def diff(s: Set, t: Set): Set = x => s(x) && !t(x)

  // 过滤
  def filter(s: Set, p: Int => Boolean): Set = x => s(x) && p(x)

  val bound = 1000

  // 判断所有元素是否满足条件
  def forall(s: Set, p: Int => Boolean): Boolean = {
    def loop(a: Int): Boolean = {
      if (a > bound) true
      else if (s(a) && !p(a)) false
      else loop(a + 1)
    }
    loop(-bound)
  }

  // 判断是否存在满足条件的元素
  def exists(s: Set, p: Int => Boolean): Boolean = {
    !forall(s, x => !p(x))
  }

  // 映射
  def map(s: Set, f: Int => Int): Set = y => exists(s, x => f(x) == y)

  // 打印集合内容
  def toString(s: Set): String = {
    val elems = for (i <- -bound to bound if contains(s, i)) yield i
    elems.mkString("{", ",", "}")
  }

  def printSet(s: Set): Unit = println(toString(s))
}
