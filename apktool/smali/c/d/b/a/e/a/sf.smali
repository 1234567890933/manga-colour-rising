.class public final Lc/d/b/a/e/a/sf;
.super Lc/d/b/a/e/a/uf;
.source ""


# instance fields
.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ir;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "storePicture"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/uf;-><init>(Lc/d/b/a/e/a/ir;Ljava/lang/String;)V

    iput-object p2, p0, Lc/d/b/a/e/a/sf;->c:Ljava/util/Map;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/sf;->d:Landroid/content/Context;

    return-void
.end method
