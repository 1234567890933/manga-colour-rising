.class public final synthetic Lc/d/b/a/e/a/qj;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final b:Ljava/lang/Runnable;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/qj;

    invoke-direct {v0}, Lc/d/b/a/e/a/qj;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/qj;->b:Ljava/lang/Runnable;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    const-string v0, "Pinged SB successfully."

    invoke-static {v0}, Lb/v/c;->C0(Ljava/lang/String;)V

    return-void
.end method
