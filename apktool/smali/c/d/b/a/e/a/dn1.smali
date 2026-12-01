.class public abstract Lc/d/b/a/e/a/dn1;
.super Lc/d/b/a/e/a/en1;
.source ""


# instance fields
.field public final c:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lorg/json/JSONObject;

.field public final e:J


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wm1;Ljava/util/HashSet;Lorg/json/JSONObject;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/wm1;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;",
            "Lorg/json/JSONObject;",
            "J)V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/en1;-><init>(Lc/d/b/a/e/a/wm1;)V

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lc/d/b/a/e/a/dn1;->c:Ljava/util/HashSet;

    iput-object p3, p0, Lc/d/b/a/e/a/dn1;->d:Lorg/json/JSONObject;

    iput-wide p4, p0, Lc/d/b/a/e/a/dn1;->e:J

    return-void
.end method


# virtual methods
.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/dn1;->a(Ljava/lang/String;)V

    return-void
.end method
