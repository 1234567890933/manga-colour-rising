.class public final Lc/d/b/a/e/a/tr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/hg1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ur0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ur0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/tr0;->a:Lc/d/b/a/e/a/ur0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/hg1;

    iget-object v0, p0, Lc/d/b/a/e/a/tr0;->a:Lc/d/b/a/e/a/ur0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ur0;->c:Lc/d/b/a/e/a/i70;

    .line 2
    new-instance v1, Lc/d/b/a/e/a/h70;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/h70;-><init>(Lc/d/b/a/e/a/hg1;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method
