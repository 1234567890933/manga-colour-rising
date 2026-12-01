.class public final Lc/d/b/a/e/a/fm1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final b:Lc/d/b/a/e/a/fm1;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# instance fields
.field public a:Landroid/content/Context;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/fm1;

    invoke-direct {v0}, Lc/d/b/a/e/a/fm1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/fm1;->b:Lc/d/b/a/e/a/fm1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
