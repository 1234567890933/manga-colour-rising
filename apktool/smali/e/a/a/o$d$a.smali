.class public Le/a/a/o$d$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/o$d;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/o$d;


# direct methods
.method public constructor <init>(Le/a/a/o$d;)V
    .locals 0

    iput-object p1, p0, Le/a/a/o$d$a;->b:Le/a/a/o$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget-object p2, p0, Le/a/a/o$d$a;->b:Le/a/a/o$d;

    iget-object p2, p2, Le/a/a/o$d;->a:Le/a/a/o;

    invoke-virtual {p2}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p2

    const/4 v0, 0x0

    invoke-static {p2, v0}, Ltech/maryandrew/mangacolorizer/Utils;->r(Landroid/content/Context;Z)V

    iget-object p2, p0, Le/a/a/o$d$a;->b:Le/a/a/o$d;

    iget-object p2, p2, Le/a/a/o$d;->a:Le/a/a/o;

    .line 1
    invoke-virtual {p2}, Le/a/a/o;->y0()V

    .line 2
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
