.class public final Lc/d/b/a/e/a/m31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/n31;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/mg1;

.field public final d:Landroid/view/View;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Landroid/content/Context;Lc/d/b/a/e/a/mg1;Landroid/view/ViewGroup;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m31;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/m31;->b:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/m31;->c:Lc/d/b/a/e/a/mg1;

    iput-object p4, p0, Lc/d/b/a/e/a/m31;->d:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/n31;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/m31;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/l31;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/l31;-><init>(Lc/d/b/a/e/a/m31;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
