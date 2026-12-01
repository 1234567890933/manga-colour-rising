.class public final synthetic Lc/d/b/a/f/b/z0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/j3;


# static fields
.field public static final a:Lc/d/b/a/f/b/j3;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/f/b/z0;

    invoke-direct {v0}, Lc/d/b/a/f/b/z0;-><init>()V

    sput-object v0, Lc/d/b/a/f/b/z0;->a:Lc/d/b/a/f/b/j3;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lc/d/b/a/f/b/r;->a:Ljava/util/List;

    sget-object v0, Lc/d/b/a/e/d/ya;->c:Lc/d/b/a/e/d/ya;

    invoke-virtual {v0}, Lc/d/b/a/e/d/ya;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/bb;

    invoke-interface {v0}, Lc/d/b/a/e/d/bb;->a()D

    move-result-wide v0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method
