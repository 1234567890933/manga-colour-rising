.class public final Lc/d/b/a/e/a/mc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        "O:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/is1<",
        "TI;TO;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ob;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ob;",
            ">;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/tb<",
            "TI;>;",
            "Lc/d/b/a/e/a/sb<",
            "TO;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mc;->a:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)",
            "Lc/d/b/a/e/a/ct1<",
            "TO;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/mc;->a:Lc/d/b/a/e/a/ct1;

    new-instance v1, Lc/d/b/a/e/a/kc;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/kc;-><init>(Lc/d/b/a/e/a/mc;Ljava/lang/Object;)V

    sget-object p1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
