.class public final Lc/d/b/a/e/a/di1;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Lc/d/b/a/e/a/x00;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/rh1;

.field public final b:Lc/d/b/a/e/a/ni1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ni1<",
            "TAdT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/ni1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/rh1;",
            "Lc/d/b/a/e/a/ni1<",
            "TAdT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/di1;->a:Lc/d/b/a/e/a/rh1;

    iput-object p2, p0, Lc/d/b/a/e/a/di1;->b:Lc/d/b/a/e/a/ni1;

    return-void
.end method
