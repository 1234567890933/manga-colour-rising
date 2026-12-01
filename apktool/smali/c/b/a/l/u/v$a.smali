.class public Lc/b/a/l/u/v$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/r/k/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/l/u/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/r/k/a$b<",
        "Lc/b/a/l/u/v<",
        "*>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lc/b/a/l/u/v;

    invoke-direct {v0}, Lc/b/a/l/u/v;-><init>()V

    return-object v0
.end method
