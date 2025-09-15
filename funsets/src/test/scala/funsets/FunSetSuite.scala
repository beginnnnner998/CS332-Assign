package funsets

import org.scalatest.FunSuite
import org.junit.runner.RunWith
import org.scalatest.junit.JUnitRunner

@RunWith(classOf[JUnitRunner])
class FunSetSuite extends FunSuite {

  import FunSets._

  test("contains is implemented") {
    assert(contains(x => true, 100))
  }

  trait TestSets {
    val s1 = singletonSet(1)
    val s2 = singletonSet(2)
    val s3 = singletonSet(3)
  }

  test("singletonSet contains its element") {
    new TestSets {
      assert(contains(s1, 1), "Singleton s1 should contain 1")
      assert(!contains(s1, 2), "Singleton s1 should not contain 2")
    }
  }

  test("union contains all elements of each set") {
    new TestSets {
      val s = union(s1, s2)
      assert(contains(s, 1), "Union should contain 1")
      assert(contains(s, 2), "Union should contain 2")
      assert(!contains(s, 3), "Union should not contain 3")
    }
  }

  test("intersect contains only common elements") {
    new TestSets {
      val s = intersect(union(s1, s2), union(s2, s3))
      assert(contains(s, 2), "Intersect should contain 2")
      assert(!contains(s, 1), "Intersect should not contain 1")
      assert(!contains(s, 3), "Intersect should not contain 3")
    }
  }

  test("diff contains elements in first set but not in second") {
    new TestSets {
      val s = diff(union(s1, s2), s2)
      assert(contains(s, 1), "Diff should contain 1")
      assert(!contains(s, 2), "Diff should not contain 2")
    }
  }

  test("filter selects elements that satisfy predicate") {
    new TestSets {
      val s = union(s1, s2)
      val filtered = filter(s, x => x % 2 == 0)
      assert(contains(filtered, 2), "Filter should contain 2")
      assert(!contains(filtered, 1), "Filter should not contain 1")
    }
  }

  test("forall checks all elements satisfy predicate") {
    new TestSets {
      val s = union(s1, s2)
      assert(forall(s, x => x > 0), "All elements are > 0")
      assert(!forall(s, x => x % 2 == 0), "Not all elements are even")
    }
  }

  test("exists checks at least one element satisfies predicate") {
    new TestSets {
      val s = union(s1, s2)
      assert(exists(s, x => x % 2 == 0), "There exists an even element")
      assert(!exists(s, x => x < 0), "No element is negative")
    }
  }

  test("map transforms elements of a set") {
    new TestSets {
      val s = union(s1, s2)
      val mapped = map(s, x => x * x)
      assert(contains(mapped, 1), "1 squared is in mapped set")
      assert(contains(mapped, 4), "2 squared is in mapped set")
      assert(!contains(mapped, 2), "2 is not in mapped set")
    }
  }

}
