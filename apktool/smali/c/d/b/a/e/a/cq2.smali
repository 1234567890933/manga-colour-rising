.class public final Lc/d/b/a/e/a/cq2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c52;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/c52<",
        "Ljava/lang/Integer;",
        "Lc/d/b/a/e/a/uo2;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Integer;

    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/uo2;->d(I)Lc/d/b/a/e/a/uo2;

    move-result-object p1

    if-nez p1, :cond_0

    sget-object p1, Lc/d/b/a/e/a/uo2;->c:Lc/d/b/a/e/a/uo2;

    :cond_0
    return-object p1
.end method
