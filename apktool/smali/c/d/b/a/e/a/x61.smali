.class public final Lc/d/b/a/e/a/x61;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/y61;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Lc/d/b/a/e/a/mg1;

.field public final c:Landroid/content/pm/PackageInfo;

.field public final d:Lc/d/b/a/a/v/b/v0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/mg1;Landroid/content/pm/PackageInfo;Lc/d/b/a/a/v/b/v0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/x61;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/x61;->b:Lc/d/b/a/e/a/mg1;

    iput-object p3, p0, Lc/d/b/a/e/a/x61;->c:Landroid/content/pm/PackageInfo;

    iput-object p4, p0, Lc/d/b/a/e/a/x61;->d:Lc/d/b/a/a/v/b/v0;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/y61;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/x61;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/t61;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/t61;-><init>(Lc/d/b/a/e/a/x61;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
