package funsets

import org.scalatest.FunSuite
import org.junit.runner.RunWith
import org.scalatest.junit.JUnitRunner

@RunWith(classOf[JUnitRunner])
class FunSetSuite extends FunSuite {

  import FunSets._

  test("contains works") {
    assert(contains(x=>true,100))
  }

  trait TestSets{
    val s1=singletonSet(1)
    val s2=singletonSet(2)
    val s3=singletonSet(3)
  }

  test("singletonSet") {
    new TestSets{
      assert(contains(s1,1))
      assert(!contains(s1,2))
    }
  }

  test("union") {
    new TestSets{
      val s=union(s1,s2)
      assert(contains(s,1))
      assert(contains(s,2))
      assert(!contains(s,3))
    }
  }

  test("intersect") {
    new TestSets{
      val s=intersect(union(s1,s2),union(s2,s3))
      assert(contains(s,2))
      assert(!contains(s,1))
      assert(!contains(s,3))
    }
  }

  test("diff") {
    new TestSets{
      val s=diff(union(s1,s2),s2)
      assert(contains(s,1))
      assert(!contains(s,2))
    }
  }

  test("filter") {
    new TestSets{
      val s=union(s1,s2)
      val f=filter(s,x=>x%2==0)
      assert(contains(f,2))
      assert(!contains(f,1))
    }
  }

  test("forall") {
    new TestSets{
      val s=union(s1,s2)
      assert(forall(s,x=>x>0))
      assert(!forall(s,x=>x%2==0))
    }
  }

  test("exists") {
    new TestSets{
      val s=union(s1,s2)
      assert(exists(s,x=>x%2==0))
      assert(!exists(s,x => x < 0))
    }
  }

  test("map") {
    new TestSets{
      val s=union(s1,s2)
      val m=map(s,x=>x*x)
      assert(contains(m,1))
      assert(contains(m,4))
      assert(!contains(m,2))
    }
  }

  test("printSet") {
    new TestSets{
      val s=union(s1,union(s2,s3))
      printSet(s)
      val f=filter(s,x=>x%2==1)
      printSet(f)
      val m=map(s,x=>x*2)
      printSet(m)
    }
  }
}
