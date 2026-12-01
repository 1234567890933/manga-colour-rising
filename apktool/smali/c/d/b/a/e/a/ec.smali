.class public final Lc/d/b/a/e/a/ec;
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
        "Lc/d/b/a/e/a/ec<",
        "TI;TO;>;"
    }
.end annotation

.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/sb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/sb<",
            "TO;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/tb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/tb<",
            "TI;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/nb;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/nb;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/tb<",
            "TI;>;",
            "Lc/d/b/a/e/a/sb<",
            "TO;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ec;->c:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/ec;->d:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/ec;->b:Lc/d/b/a/e/a/tb;

    iput-object p4, p0, Lc/d/b/a/e/a/ec;->a:Lc/d/b/a/e/a/sb;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)",
            "Lc/d/b/a/e/a/ct1<",
            "TO;>;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ec;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method

.method public final b(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)",
            "Lc/d/b/a/e/a/ct1<",
            "TO;>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/ec;->c:Lc/d/b/a/e/a/nb;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/nb;->b(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/hb;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/bc;

    invoke-direct {v2, p0, v1, p1, v0}, Lc/d/b/a/e/a/bc;-><init>(Lc/d/b/a/e/a/ec;Lc/d/b/a/e/a/hb;Ljava/lang/Object;Lc/d/b/a/e/a/dn;)V

    new-instance p1, Lc/d/b/a/e/a/cc;

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/cc;-><init>(Lc/d/b/a/e/a/dn;Lc/d/b/a/e/a/hb;)V

    invoke-virtual {v1, v2, p1}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    return-object v0
.end method
