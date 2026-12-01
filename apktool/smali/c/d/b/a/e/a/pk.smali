.class public final synthetic Lc/d/b/a/e/a/pk;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/wk;


# static fields
.field public static final a:Lc/d/b/a/e/a/wk;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/pk;

    invoke-direct {v0}, Lc/d/b/a/e/a/pk;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/pk;->a:Lc/d/b/a/e/a/wk;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ys;)Ljava/lang/Object;
    .locals 1

    invoke-interface {p1}, Lc/d/b/a/e/a/ys;->z()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ys;->r()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p1, ""

    return-object p1

    :cond_0
    return-object v0
.end method
