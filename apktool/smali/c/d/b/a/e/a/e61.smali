.class public final Lc/d/b/a/e/a/e61;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/f61;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Landroid/view/ViewGroup;

.field public final c:Landroid/content/Context;

.field public final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Landroid/view/ViewGroup;Landroid/content/Context;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/dt1;",
            "Landroid/view/ViewGroup;",
            "Landroid/content/Context;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/e61;->a:Lc/d/b/a/e/a/dt1;

    iput-object p4, p0, Lc/d/b/a/e/a/e61;->d:Ljava/util/Set;

    iput-object p2, p0, Lc/d/b/a/e/a/e61;->b:Landroid/view/ViewGroup;

    iput-object p3, p0, Lc/d/b/a/e/a/e61;->c:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/f61;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/e61;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/d61;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/d61;-><init>(Lc/d/b/a/e/a/e61;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
